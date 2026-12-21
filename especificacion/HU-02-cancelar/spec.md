# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva que realicé **para** liberar el laboratorio si ya no lo necesito.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado una reserva activa realizada por el estudiante, cuando el estudiante la cancela dentro del plazo permitido, entonces la reserva queda cancelada.
  [NECESITA ACLARACIÓN: ¿con cuánta anticipación mínima se puede cancelar una reserva?]
  [NECESITA ACLARACIÓN: después de cancelar, ¿qué pasa con el laboratorio y con el límite de reservas del estudiante?]
- **CA-07 · Cancelación tardía.** Dado una reserva activa, cuando el estudiante intenta cancelarla fuera del plazo permitido, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».
- **CA-08 · Reserva de otra persona.** Dado una reserva hecha por un estudiante, cuando otro estudiante intenta cancelarla, entonces [COMPLETAR].
  [NECESITA ACLARACIÓN: ¿puede un estudiante cancelar la reserva de otro? ¿Qué mensaje se muestra?]
- **CA-09 · Reserva inexistente.** Dado un número de reserva que no existe, cuando un estudiante intenta cancelarlo, entonces el sistema rechaza la cancelación con el mensaje «[COMPLETAR]».

## Fuera de alcance

- Cancelaciones realizadas por docentes o administradores.
