# Pruebas de funcionamiento

| # | Caso | Cómo probarlo | Resultado esperado | Resultado obtenido |
|---|---|---|---|---|
| 1 | Registrar animal válido | Opción 1, Pato, ID 1 | Registro exitoso | Registro exitoso |
| 2 | ID existente | Registrar otra vez el ID 1 | Rechazado | Rechazado: el ID ya existe |
| 3 | Edad negativa | Registrar con edad -1 | Rechazada | Rechazado: La edad no puede ser negativa |
| 4 | Peso negativo | Registrar con peso -5 | Rechazado | Rechazado: El peso debe ser mayor que cero |
| 5 | Buscar animal inexistente | Opción 3, ID 99 | Mensaje informativo | No existe un animal con ese ID |
| 6 | Pato vuela con energía 100 | Opción 10, Volar | 85 | 85 |
| 7 | Elefante intenta volar | Opción 10, Volar | Capacidad no soportada | Capacidad no soportada |
| 8 | Delfín nada con energía 5 | Opción 10, Nadar | Energía insuficiente | Energía insuficiente (queda en 5) |
| 9 | Alimentar sin parámetros con energía 90 | Opción 11, cantidad 0 | 100 | 100 |
| 10 | Descansar 30 min con energía 80 | Opción 12, 30 minutos | 100 | 100 |
| 11 | Duplicar animal | Opción 13, nuevo ID 10 | Objeto independiente | Se crea el animal con ID 10 |
| 12 | Modificar copia | Opción 5 sobre el ID 10 | Original sin cambios | El original conserva su nombre |
| 13 | Eliminar animal | Opción 6, luego opción 9 | Colecciones actualizadas | Ya no aparece en las listas |
| 14 | Clasificar varias capacidades | Opciones 9 y 14 | Listas correspondientes | El pato aparece en 3 listas |
| 15 | Estadísticas sin animales | Opción 15 al iniciar | Sin errores | Total de animales: 0 |
| 16 | Opción inválida | Opción 77 | Mensaje y retorno al menú | Opción inválida y vuelve al menú |
