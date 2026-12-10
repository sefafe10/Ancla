# Ancla

Aplicación Android nativa gratuita de apoyo personal y autocuidado, offline-first y sin analítica conductual. Ancla no diagnostica, trata ni previene suicidios; no es una línea de emergencia ni un servicio de vigilancia y no sustituye profesionales o emergencias. Los ejercicios de autocuidado no han tenido revisión clínica formal en esta versión.

## Funciones actuales

- Acceso a «Ayuda ahora» y apertura manual del marcador (`ACTION_DIAL`); la app no llama ni envía alertas automáticamente.
- Onboarding para seleccionar España, México o Colombia y opción para omitirlo y completar más tarde. No se inventan números para países no identificados.
- Pantalla «Necesito ayuda ahora» accesible en cualquier momento, con emergencias, línea de apoyo, contacto favorito, plan, refugio y ejercicios opcionales.
- Plan personal, contactos de confianza, refugio opcional de notas breves propias, registro del estado emocional, evolución, diario, respiración, grounding, atención plena, relajación, pequeños pasos y recursos educativos.
- Datos locales cifrados con AES-GCM y Android Keystore. Sin cuenta ni backend de usuarios.
- Acción de borrado de los datos locales de Ancla, con confirmación.
- Directorio de centros y recursos en la app mediante Photon y OpenStreetMap, con radio configurable y enlaces a fichas de Google Maps. La ubicación solo se solicita al tocar «Buscar cerca de mí»; consulta el aviso de datos de esa pantalla.

## Compilar

Requisitos: Android SDK 36 y JDK 17.

```powershell
./gradlew testDebugUnitTest
./gradlew lintDebug
./gradlew assembleDebug
```

El APK de depuración es solo para pruebas internas y no debe distribuirse como lanzamiento. Revisa [la lista de publicación](docs/RELEASE_CHECKLIST.md).

## Privacidad y límites

Lee [Privacidad y seguridad](docs/PRIVACY_AND_SECURITY.md), [estado de implementación](docs/IMPLEMENTATION_STATUS.md) y [revisión clínica y de experiencia](docs/CLINICAL_REVIEW_CHECKLIST.md). Las funciones no están clínicamente validadas; la preparación pública y los aspectos legales, de privacidad, seguridad y accesibilidad siguen pendientes.

## Sitio web

El borrador está en `website/`. Se compila con Vite para Firebase Hosting y contiene un formulario preparado para Cloud Firestore y App Check que sigue desactivado. El proyecto `ancla-222e2` y Hosting están provisionados; la web y las reglas locales de Firestore no se han desplegado. No hay APK de release firmado. Consulta [distribución web](docs/WEB_DISTRIBUTION.md).

## Marca y licencia

La app y la web usan los logotipos proporcionados por Sergio en `app/src/main/res/drawable-nodpi/` y `website/assets/`. El repositorio no tiene licencia definida. Sergio debe decidir por separado la licencia del código, la estrategia de visibilidad/acceso de GitHub y los derechos de uso del nombre, logotipo y contenidos antes de distribuir.
