# Guía de entrega — AVIAN 1.7 Christmas Edition

## Con varios días de anticipación
1. Crea un repositorio nuevo y PRIVADO en GitHub y sube el contenido de la carpeta AVIAN (incluida `.github`).
2. Sigue SEGURIDAD_FIRMA.md para crear tu llave y cargar los 4 secretos. Guarda el archivo `.jks` y las contraseñas fuera del repositorio.
3. En la pestaña Actions espera el check verde y descarga `AVIAN-release-apk` (o `AVIAN-debug-apk` si no cargaste los secretos).
4. Revisa las fichas (ver "Estado de verificación" en cada ave y en Sobre AVIAN). Corrige lo que encuentres.
5. Opcional: agrega fotos siguiendo CREDITOS_FOTOS.md y vuelve a compilar.

## El día antes, en el celular de tu papá
1. Desinstala cualquier AVIAN anterior (cambió la llave de firma; se borran datos de prueba).
2. Instala el APK. Si Android lo pide, permite "Instalar apps desconocidas" para la app desde la que lo abriste.
3. Abre AVIAN. En Inicio > "Sobre AVIAN y dedicatoria" escribe el "Para", el "De" y el mensaje, y guarda.
4. Prueba: buscar un ave, abrir una ficha, marcar favorita, registrar y editar una observación, ver estadísticas, jugar la trivia, activar modo avión y abrir de nuevo la app.
5. Borra tus observaciones y favoritas de prueba para que parta limpia.

## Respaldo
- Estadísticas > Exportar copia genera un archivo `avian-copia.json`. Importar solo agrega, nunca borra.

## Si algo falla
- Actions en rojo: copia las últimas líneas rojas del paso que falló y pídele ayuda a Claude con ese texto.
- "App no instalada": desinstala la versión anterior e instala de nuevo.
- Nunca cambies la llave de firma después de la instalación final: obligaría a desinstalar y se perderían los datos.
