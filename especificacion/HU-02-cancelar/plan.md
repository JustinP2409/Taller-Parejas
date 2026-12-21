# Plan técnico · HU-02

## Decisiones

- Método nuevo en `ServicioReservas`: `public void cancelar(int idReserva, String estudiante, LocalDateTime ahora)`
- Cómo se obtiene la hora actual (ver principio 6 de la constitución): Se recibe como parámetro `LocalDateTime ahora` en `cancelar(...)`; no se llama a `LocalDateTime.now()` dentro de la lógica.
- Qué excepción se lanza en cada criterio de rechazo (CA-07, CA-08, CA-09): `IllegalArgumentException` en los tres casos: CA-07 con «Solo se puede cancelar con al menos 1 hora de anticipación», CA-08 con «Solo quien hizo la reserva puede cancelarla» y CA-09 con «La reserva no existe».

## Pruebas

- Archivo de pruebas: `src/test/java/reservas/CancelarTest.java`
