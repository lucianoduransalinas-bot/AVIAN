# Informe de pruebas — AVIAN 1.7 Christmas Edition

## Ejecutadas (con evidencia)
| Prueba | Resultado |
|---|---|
| SQL de las migraciones 1→2 y 2→3 sobre SQLite: desde v1, desde v2 con datos, e instalación nueva | PASÓ: los datos se conservan y el esquema migrado coincide con el de una instalación nueva |
| Código de datos compilado con kotlinc 2.0.20 (fichas, entidades, zonas, verificación, reglas de respaldo) y ejecutado | PASÓ: 112 especies, ids y nombres únicos, códigos UICN válidos, zonas e ids verificados coherentes |
| Revisión estática (llaves, paréntesis, imports) sobre todos los archivos Kotlin | PASÓ |

## No ejecutadas todavía
| Prueba | Cómo hacerla |
|---|---|
| Compilación Gradle y pruebas unitarias (testDebugUnitTest) | Las corre GitHub Actions al subir el proyecto |
| Pantallas, navegación, búsqueda, filtros, fichas, favoritas, observaciones, estadísticas, trivia | Probar el APK en un celular |
| Room dentro de Android y migración real desde una v1.7 instalada | Actualizar encima de una instalación con datos |
| Exportar e importar copias | En el celular, con un archivo exportado |
| Modo avión y fotografías | En el celular |

No hay pruebas automáticas de interfaz ni de migración con Room (exportSchema está desactivado).
