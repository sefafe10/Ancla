# Ancla

Aplicación Android nativa de apoyo emocional, offline-first y sin analítica conductual. Ancla no es terapia, diagnóstico, línea de emergencia ni servicio de vigilancia.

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

Lee [Privacidad y seguridad](docs/PRIVACY_AND_SECURITY.md), [estado de implementación](docs/IMPLEMENTATION_STATUS.md) y [revisión clínica pendiente](docs/CLINICAL_REVIEW_CHECKLIST.md). Requiere revisión profesional, jurídica y de seguridad antes de presentarse como lista para distribución.

## Sitio web

El borrador está en `website/`. Se compila con Vite para Firebase Hosting y contiene un formulario de feedback preparado para Cloud Firestore y App Check, pero desactivado hasta completar la configuración, seguridad y revisión de privacidad. No está publicado, no se ha seleccionado proyecto ni desplegado. No hay APK de release firmado. Consulta [distribución web](docs/WEB_DISTRIBUTION.md).

## Marca y licencia

La app y la web usan los logotipos originales proporcionados por Sergio en `app/src/main/res/drawable-nodpi/` y `website/assets/`. No se añade ni modifica una licencia; debe definirse antes de distribución.
