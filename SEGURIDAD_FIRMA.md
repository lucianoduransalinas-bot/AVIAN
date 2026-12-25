# Seguridad de la firma de AVIAN

## Qué se corrigió
- Se eliminó `app/avian-debug.jks` y la contraseña escrita en `app/build.gradle.kts`.
- Gradle ahora lee la llave solo desde variables de entorno que GitHub Actions carga desde "Secrets".
- `.gitignore` bloquea `*.jks`, `*.keystore` y `keystore.properties`.
- La llave anterior y su contraseña (`avian123`) quedaron expuestas: considérala comprometida y no la reutilices.

## Qué pasa con las apps ya instaladas
Android solo instala una actualización si el APK nuevo está firmado con la MISMA llave que el instalado.
- Si el celular tiene una versión 1.0 a 1.4: estaba firmada con una llave temporal de GitHub. Cambiar de llave obliga a desinstalar una vez.
- Si tiene una 1.5 a 1.7: estaba firmada con `avian-debug.jks`. También obliga a desinstalar una vez.
Desinstalar borra favoritas y observaciones de ese celular. Hazlo ANTES de la instalación final en el celular de tu papá, y después no cambies más la llave.

## Crear tu llave propia (una sola vez, en tu PC)
1. Instala Java 17 (Temurin) desde https://adoptium.net
2. En una consola, en una carpeta que NO sea el repositorio:
   keytool -genkeypair -v -keystore avian-release.jks -alias avian -keyalg RSA -keysize 2048 -validity 10000
   Elige una contraseña larga y anótala. Responde las preguntas (nombre, país CL).
3. Convierte la llave a texto (PowerShell):
   [Convert]::ToBase64String([IO.File]::ReadAllBytes("avian-release.jks")) | Set-Clipboard
4. En GitHub: repositorio > Settings > Secrets and variables > Actions > New repository secret. Crea cuatro:
   AVIAN_KEYSTORE_BASE64  (pega lo copiado)
   AVIAN_KEYSTORE_PASSWORD
   AVIAN_KEY_ALIAS  (avian)
   AVIAN_KEY_PASSWORD  (la misma contraseña, si no pusiste otra)
5. Guarda `avian-release.jks` y las contraseñas en un lugar seguro FUERA del repositorio (un pendrive, por ejemplo). Si las pierdes, nadie podrá actualizar la app sin desinstalarla.

Con los secretos cargados, cada compilación sale firmada con tu llave y Actions además genera un APK Release (artefacto AVIAN-release-apk).

## Historial del repositorio
Borrar el archivo no lo quita del historial de Git. Si el repositorio es público, la llave vieja sigue visible. Lo más simple: crea un repositorio nuevo y PRIVADO, y sube el proyecto limpio.
