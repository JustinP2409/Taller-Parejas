# HU-02 · Cancelar una reserva

**Como** estudiante **quiero** cancelar una reserva que realicé **para** liberar el laboratorio si ya no lo necesito.

## Criterios de aceptación

- **CA-06 · Cancelación a tiempo.** Dado una reserva activa realizada por el estudiante, cuando el estudiante la cancela con al menos 1 hora de anticipación (incluido exactamente 1 hora antes del inicio), entonces la reserva queda cancelada, el laboratorio queda libre en ese horario y la reserva deja de contar para el límite del estudiante.
- **CA-07 · Cancelación tardía.** Dado una reserva activa realizada por el estudiante, cuando el estudiante intenta cancelarla con menos de 1 hora de anticipación, entonces el sistema rechaza la cancelación con el mensaje «Solo se puede cancelar con al menos 1 hora de anticipación».
- **CA-08 · Reserva de otra persona.** Dado una reserva realizada por un estudiante, cuando otro estudiante intenta cancelarla, entonces el sistema rechaza la cancelación con el mensaje «Solo quien hizo la reserva puede cancelarla».
- **CA-09 · Reserva inexistente.** Dado un número de reserva que no existe, cuando un estudiante intenta cancelarlo, entonces el sistema rechaza la cancelación con el mensaje «La reserva no existe».

## Fuera de alcance

- Cancelaciones realizadas por docentes o administradores.
