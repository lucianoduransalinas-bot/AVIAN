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

## Pendiente
Fotos de las aves, verificar datos científicos, más especies, probar en celular y modo avión, generar APK de lanzamiento firmado.
Nada está marcado como PROBADO: no se pudo compilar en el entorno de desarrollo.
