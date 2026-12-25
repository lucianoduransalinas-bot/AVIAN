# DEVELOPMENT_LOG

## Etapa 1 — Fundamentos
- Proyecto Android base, Compose, Material 3, tema verde bosque: IMPLEMENTADO (sin compilar aún)
- Navegación inferior (Inicio, Enciclopedia, Colección, Identificar): IMPLEMENTADO (sin probar)
- Pantalla de inicio: IMPLEMENTADO (sin probar)
- Pantalla Identificar con aviso de "versión futura", sin resultados simulados: IMPLEMENTADO (sin probar)
- GitHub Actions para generar APK: IMPLEMENTADO (sin ejecutar)

## Etapa 2-3 (parcial) — Enciclopedia y base de datos
- Room: entidad BirdSpecies, BirdDao, AvianDatabase, BirdRepository: IMPLEMENTADO (sin compilar)
- 8 especies iniciales con ficha científica; todas con dataStatus "Por verificar": IMPLEMENTADO
- Buscador (nombre común/científico) y filtro por familia: IMPLEMENTADO (sin probar)
- Ficha de especie con insignia de conservación: IMPLEMENTADO (sin probar)
- Fotos locales: PENDIENTE (hoy se muestra un recuadro; falta conseguir imágenes con licencia libre)

## Etapa 4 — Funcionalidades
- Entidades Favorite y Observation, CollectionDao, CollectionRepository: IMPLEMENTADO (sin compilar)
- Favoritas (corazón en la ficha) y Mi colección con pestañas: IMPLEMENTADO (sin probar)
- Observaciones con fecha y notas, eliminar registros, últimas observaciones en Inicio: IMPLEMENTADO (sin probar)
- Identificar: selector de fotografía con previsualización, motor NoIdentifier (sin IA ni resultados simulados): IMPLEMENTADO (sin probar)
- Ícono vectorial, 12 especies, prueba unitaria de SeedData: IMPLEMENTADO (prueba escrita, no ejecutada)

## Versión 1.1 — Toque de regalo
- Dedicatoria editable (core/common/Dedicatoria.kt): IMPLEMENTADO (sin probar)
- Ave del día en Inicio (cambia cada día, offline): IMPLEMENTADO (sin probar)
- Progreso "has observado X de N especies": IMPLEMENTADO (sin probar)
- Trivia "¿Qué ave es?" con 8 preguntas aleatorias: IMPLEMENTADO (sin probar)

## Versión 1.2
- 10 especies nuevas (ahora 22): IMPLEMENTADO (prueba SeedDataTest las cubre; no ejecutada acá)
- Modo oscuro automático según el celular: IMPLEMENTADO (sin probar)
- Los datos nuevos se agregan sin borrar favoritas ni observaciones: IMPLEMENTADO (sin probar)

## Versión 1.3 — Verificación (dic. 2026)
- Estado de conservación contrastado con BirdLife/UICN: cóndor andino corregido de NT a VU; ñandú de NT a LC; pingüino de Magallanes LC y pelícano NT confirmados.
- Pelícano: tamaño, distribución y conducta de pesca corregidos.
- NO re-verificados aún: el resto de las especies y los demás campos (tamaños, hábitat, reproducción).
- Plantilla de fotos y créditos: CREDITOS_FOTOS.md

## Versión 1.4 — Aves de la Araucanía
- 28 especies nuevas (ahora 50), la mayoría presentes en la Araucanía: IMPLEMENTADO (sin compilar)
- Filtro "Araucanía" en la enciclopedia (lista ARAUCANIA_IDS): IMPLEMENTADO (sin probar)
- Todas las especies nuevas "Por verificar", incluido su estado de conservación

## Versión 1.5 — Todo el país y revisión de problemas
- 27 especies nuevas (ahora 77): norte, altiplano, centro, austral e Isla de Pascua: IMPLEMENTADO (sin compilar)
- Filtros por zona (Norte, Araucanía, Austral, Isla de Pascua): IMPLEMENTADO (sin probar)
- Validación de datos: 77 ids consecutivos y sin repetidos, sin nombres comunes ni científicos duplicados: PROBADO (script)
- Firma fija del APK (app/avian-debug.jks): IMPLEMENTADO. Primera vez hay que desinstalar la versión anterior; después se instala encima sin perder datos.
- La migración destructiva de Room ahora solo aplica a la versión 1 (nunca entregada): IMPLEMENTADO

## Versión 1.6 — 112 especies y revisión de problemas
- 35 especies nuevas (costa, humedales, campo, ciudad, sur): IMPLEMENTADO (sin compilar)
- Revisión estática (llaves y paréntesis balanceados, imports con declaración, ids consecutivos, nombres únicos): PROBADO (script)
- Firma del APK: solo usa la llave fija si el archivo avian-debug.jks está en el repositorio, para que la compilación no falle si no se subió.
- Pruebas unitarias nuevas: nombres comunes y científicos únicos, y zonas con ids existentes (se ejecutan en Actions).

## Versión 1.7 — Definitiva
- Pantalla "Sobre AVIAN": versión, cuántas fichas están por verificar y dedicatoria editable dentro de la app (se guarda en el celular): IMPLEMENTADO (sin compilar)
- Compartir ficha de una especie y compartir la lista de observaciones (menú de compartir de Android): IMPLEMENTADO (sin probar)
- Marca "✓ Vista" en la enciclopedia y filtro "Amenazadas" (NT, VU, EN, CR): IMPLEMENTADO (sin probar)
- Récord de la trivia guardado en el celular: IMPLEMENTADO (sin probar)

## Corrección 1 — Seguridad de la firma
- Eliminado app/avian-debug.jks y la contraseña en build.gradle.kts; firma por variables de entorno y secretos de GitHub: IMPLEMENTADO (sin compilar)
- Flujo de Actions con APK debug y, si hay secretos, APK release firmado: IMPLEMENTADO (sin ejecutar)
- .gitignore bloquea llaves: IMPLEMENTADO
- Ver SEGURIDAD_FIRMA.md

## Corrección 2 — Room y observaciones (edición Christmas)
- Room v3 con migraciones reales 1→2 y 2→3; se eliminó la migración destructiva: IMPLEMENTADO (sin compilar ni probar en dispositivo)
- Filtro "Amenazadas" ahora solo VU, EN y CR (NT ya no cuenta): IMPLEMENTADO
- Observaciones con lugar, cantidad y comportamiento opcionales, y edición: IMPLEMENTADO (sin probar)
- Pantalla "Mis estadísticas" con datos de Room: IMPLEMENTADO (sin probar)
- Límite conocido: exportSchema = false, por eso no hay prueba automática de migraciones; probar a mano actualizando desde la versión 1.7 instalada.

## Corrección 3 — Copia de seguridad, verificación y guía
- Exportar/importar JSON (solo agrega, valida, evita duplicados): IMPLEMENTADO (reglas probadas con kotlinc; flujo con el celular sin probar)
- Verificación separada por tipo de dato; conservación verificada en 12 fichas con BirdLife/UICN: IMPLEMENTADO
- Corregido: picaflor de Arica CR (antes EN) y endémico de Chile
- GUIA_ENTREGA.md e INFORME_PRUEBAS.md actualizados

## Etapa 4 — Fotografías
- 49 fotos de Wikimedia Commons (CC0, PD, CC BY, CC BY-SA) incorporadas en assets/birds, con créditos dentro de la app y en CREDITOS_FOTOS.md: IMPLEMENTADO (sin compilar ni probar en celular)
- Retiradas 6 fotos que no mostraban al ave; 57 fotos sin licencia documentada quedaron fuera
- Pruebas nuevas: cada crédito tiene archivo, cada foto tiene crédito, licencias redistribuibles

## Etapa 5 — Más fotografías
- Se agregaron 56 fotos con créditos del archivo CREDITOS_FOTOS_V2_4.md; total 105 de 112 fichas con foto: IMPLEMENTADO (sin compilar ni probar en celular)
- Fotos 48 y 100 con licencia por confirmar en Commons; la 47 se descartó por calidad

## Etapa 6 — Torcaza
- Foto 47 (torcaza, silueta) incorporada con su crédito (Fernando Pizarro C, CC BY-SA 4.0); total 106 de 112 fichas con foto: IMPLEMENTADO (sin compilar ni probar en celular)
- Quedan sin foto: 12, 13, 22, 24, 27 y 93

## Pendiente
Fotos de las aves, verificar datos científicos, más especies, probar en celular y modo avión, generar APK de lanzamiento firmado.
Nada está marcado como PROBADO: no se pudo compilar en el entorno de desarrollo.
