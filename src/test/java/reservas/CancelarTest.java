package reservas;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import java.time.LocalDateTime;

import org.junit.Test;

public class CancelarTest {

    private final ServicioReservas servicio = new ServicioReservas();
    private final LocalDateTime jueves10am = LocalDateTime.of(2026, 12, 10, 10, 0);

    @Test
    public void cancelacionATiempoLiberaLaboratorioYCupo() {
        // Verifica: CA-06
        Reserva r1 = servicio.reservar("ana", "LAB-1", jueves10am, 1);
        servicio.reservar("ana", "LAB-2", jueves10am, 1);
        LocalDateTime exactamenteUnaHoraAntes = jueves10am.minusHours(1);

        servicio.cancelar(r1.getId(), "ana", exactamenteUnaHoraAntes);

        assertTrue(servicio.estaLibre("LAB-1", jueves10am, r1.getFin()));
        // Recupera el cupo: puede hacer una tercera reserva sin superar el límite de 2 activas
        Reserva r3 = servicio.reservar("ana", "LAB-3", jueves10am, 1);
        assertEquals("ana", r3.getEstudiante());
    }

    @Test
    public void cancelacionTardiaSeRechazaConMensajeExacto() {
        // Verifica: CA-07
        Reserva r = servicio.reservar("ana", "LAB-1", jueves10am, 1);
        LocalDateTime treintaMinAntes = jueves10am.minusMinutes(30);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(r.getId(), "ana", treintaMinAntes));
        assertEquals("Solo se puede cancelar con al menos 1 hora de anticipación", e.getMessage());
        assertFalse(servicio.estaLibre("LAB-1", jueves10am, r.getFin()));
    }

    @Test
    public void cancelarReservaDeOtroEstudianteSeRechaza() {
        // Verifica: CA-08
        Reserva r = servicio.reservar("ana", "LAB-1", jueves10am, 1);
        LocalDateTime dosHorasAntes = jueves10am.minusHours(2);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(r.getId(), "luis", dosHorasAntes));
        assertEquals("Solo quien hizo la reserva puede cancelarla", e.getMessage());
    }

    @Test
    public void cancelarReservaInexistenteSeRechaza() {
        // Verifica: CA-09
        LocalDateTime dosHorasAntes = jueves10am.minusHours(2);

        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> servicio.cancelar(9999, "ana", dosHorasAntes));
        assertEquals("La reserva no existe", e.getMessage());
    }
}
