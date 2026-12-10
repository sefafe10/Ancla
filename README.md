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

El APK de depuración es solo para pruebas internas. La versión de lanzamiento 0.2.0 se genera firmada y se distribuirá como asset de una GitHub Release; no se incluye el APK en el repositorio.

## Privacidad y límites

Lee [Privacidad y seguridad](docs/PRIVACY_AND_SECURITY.md), [estado de implementación](docs/IMPLEMENTATION_STATUS.md) y [revisión clínica y de experiencia](docs/CLINICAL_REVIEW_CHECKLIST.md). Las funciones no están clínicamente validadas; la preparación pública y los aspectos legales, de privacidad, seguridad y accesibilidad siguen pendientes.

## Sitio web

La web pública está en [ancla-222e2.web.app](https://ancla-222e2.web.app). El formulario de feedback continúa desactivado y el aviso de privacidad sigue marcado como borrador; no se deben presentar como definitivos ni activarse los envíos. Firebase Hosting usa el plan Spark y la APK se distribuye desde GitHub Releases, no desde Firebase. Consulta [distribución web](docs/WEB_DISTRIBUTION.md).

## Descargar

- [Ancla 0.2.0 para Android (APK firmada)](https://github.com/sefafe10/Ancla/releases/latest/download/app-release.apk)
- SHA-256: `EA0C3CFA3295E55ED26EA5C40D5AF8B675281205BCACAB7DD0D52F1678206593`

## Marca y licencia

La app y la web usan los logotipos proporcionados por Sergio en `app/src/main/res/drawable-nodpi/` y `website/assets/`. El repositorio no tiene licencia definida. Sergio debe decidir por separado la licencia del código, la estrategia de visibilidad/acceso de GitHub y los derechos de uso del nombre, logotipo y contenidos antes de distribuir.
