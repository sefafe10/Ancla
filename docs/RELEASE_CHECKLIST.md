# Preparación para publicar Ancla

## Estado actual

- Ancla es una app gratuita de apoyo personal y autocuidado. No añadir publicidad, suscripciones ni pagos dentro de la app.
- La web es un borrador local; Firebase Hosting está provisionado, pero no se ha desplegado contenido.
- El formulario de feedback está desactivado. No se han enviado comentarios de prueba.
- No existe un APK de release firmado y verificado. El APK debug local no es una versión pública.
- No se ha creado ni usado una clave de firma de producción. No hay licencia elegida para el repositorio y no se ha decidido la estrategia de GitHub.
- El repositorio de GitHub es público y no contiene licencia definida (consulta de solo lectura del 10/12/2026). El código sigue accesible aunque se haya retirado el enlace desde la web.
- Canal previsto para distribución sin facturación: publicar la web estática en Firebase Hosting Spark y alojar el APK como asset de una GitHub Release. Firebase Hosting Spark bloquea archivos `.apk`; no cambiar a Blaze para alojarlos. GitHub Releases incluye también archivos de código fuente de la etiqueta, y el repositorio ya es público.
- No afirmar que Ancla diagnostica, trata o previene suicidios, ni que sustituye profesionales o emergencias. Los ejercicios no han tenido revisión clínica formal en esta versión; feedback de uso no equivale a validación clínica.
- Firebase permanece en Spark y sin facturación. No desplegar ni cambiar el plan como parte de estas comprobaciones.

## Verificaciones locales

Desde la raíz, con Android SDK 36 y JDK 17:

```powershell
./gradlew testDebugUnitTest
./gradlew lintDebug
./gradlew assembleDebug
./gradlew lintRelease
./gradlew assembleRelease
npm run site:build
```

Estos comandos son compilaciones y verificaciones locales; no publican ni despliegan. `assembleRelease` sin keystore produce un APK sin firmar que no se debe distribuir. Registrar sus resultados por versión. Instalar el APK debug solo en dispositivos de prueba y no incluir información personal en logs o capturas.

## Prioridad 0 — antes de cualquier publicación

- [ ] Completar los campos `[PENDIENTE: ...]` del borrador de privacidad con datos que Sergio proporcione y asesoría jurídica confirme. No inventar responsable, contacto, plazo, base jurídica ni derechos/procedimientos aplicables.
- [ ] Revisar el texto legal final, público objetivo, edades, territorios, responsabilidades y afirmaciones permitidas. No presentar el producto como dispositivo médico ni prometer eficacia.
- [ ] Verificar vigencia, cobertura, horarios, alcance y enlaces de teléfonos de apoyo/emergencias justo antes de publicar; incluir fuentes oficiales y describir limitaciones territoriales.
- [ ] Completar pruebas funcionales en dispositivos Android reales, TalkBack, ampliación de texto, navegación, modo avión, ausencia de telefonía, inicio en frío y rutas de ayuda.
- [ ] Probar una actualización desde una versión anterior con datos ficticios y confirmar que los datos cifrados se conservan; probar borrado local y recuperación ante errores.
- [ ] Revisión independiente de código, permisos, dependencias, seguridad y privacidad; inspección autorizada del tráfico y comprobación de accesibilidad web en móvil/tablet/escritorio.
- [ ] Decidir licencia del código y estrategia de visibilidad/acceso de GitHub. Separar esa decisión de los derechos sobre nombre, logotipo y contenidos.
- [ ] Definir dominio, responsable, canal de soporte y proceso de incidencias.

## Publicar primero la web informativa

- [ ] Retirar todos los marcadores del borrador de privacidad y aprobar los textos.
- [ ] Decidir si se publica el feedback. Si sí: decidir plazo de conservación, completar información de privacidad, desplegar las reglas locales de Firestore en el proyecto correcto, confirmar acceso create-only y denegación de lectura/actualización/borrado, activar enforcement de App Check y probar rechazo/aceptación sin datos personales. No usar comentarios de prueba reales.
- [ ] Revisar las cuotas y mantener Firebase en el plan gratuito; la disponibilidad puede detenerse al agotarse cuotas.
- [ ] Confirmar que no hay enlaces al repositorio hasta decidir licencia y estrategia GitHub.
- [ ] Autorizar por separado el despliegue de Hosting, verificar HTTPS, cabeceras, enlaces, formulario y rollback.

## Ofrecer la app para descarga

- [ ] Decidir el canal de distribución y revisar los requisitos vigentes de Google Play o distribución directa.
- [ ] Si se elige GitHub Releases, comprobar que el release y su snapshot de código fuente son adecuados para la estrategia pública/no licenciada del repositorio.
- [ ] Comprobar los requisitos vigentes de verificación de desarrollador de Android para el canal elegido.
- [ ] Sergio crea y custodia la clave de firma de release fuera del repositorio y define una recuperación segura; esta tarea no está autorizada en la preparación actual.
- [ ] Generar una versión release no depurable, revisar paquete/versión y verificar firma con `apksigner` y huella.
- [ ] Calcular SHA-256, probar instalación limpia y actualización conservando los datos, y comprobar que la URL sirve el APK esperado.
- [ ] Publicar solo después de autorización expresa y con un plan de retirada/reversión. No distribuir APK de depuración.

## Explorar una colaboración con clínicas

- [ ] Definir por separado el propósito de colaboración, servicios concretos (adaptación, mantenimiento, alojamiento, soporte o implantación), precio y modelo comercial.
- [ ] Definir por separado tratamiento de datos, roles y responsabilidades, seguridad, soporte, incidentes, retención y cualquier integración.
- [ ] Acordar qué afirmaciones se permiten. No afirmar aprobación, certificación, validación clínica ni eficacia sin evidencia y autorización.
- [ ] Revisar licencia del código y derechos de nombre, logotipo y contenidos antes de ofrecer adaptación o uso institucional.

## Fuentes técnicas

- Firma Android: https://developer.android.com/studio/publish/app-signing
- Verificación Android: https://developer.android.com/developer-verification
- Política de licencias de Google Play: https://support.google.com/googleplay/android-developer/answer/9858738
