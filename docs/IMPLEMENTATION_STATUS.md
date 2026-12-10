# Estado de implementación de Ancla

Revisión de trabajo: 10 de diciembre de 2026. Este documento describe el repositorio local; no es una declaración de preparación para producción.

## Resultado de auditoría

- Android nativo: Kotlin, Jetpack Compose, un módulo `app`, Android SDK 36 y JDK 17.
- Almacenamiento local: un bloque JSON cifrado con AES-GCM; clave en Android Keystore. No hay cuentas ni backend de Ancla.
- Permisos observados: Internet y ubicación aproximada. No se declaran llamada directa, SMS, libreta de contactos ni ubicación en segundo plano.
- Ayuda: acceso persistente a «Ayuda ahora», `ACTION_DIAL`, recursos disponibles antes de completar el onboarding y opción para omitirlo.
- Datos: los errores al descifrar bloquean el guardado para proteger el bloque anterior; hay acción explícita para borrar datos locales.
- Actividades existentes: plan personal, registro del ánimo, evolución, diario, contactos, respiración, grounding, relajación, atención plena, pequeños pasos y recursos.
- Directorio: búsqueda manual a Photon con radio aplicado en la consulta geográfica, caché temporal en memoria y fichas que se pueden abrir en Google Maps. Los datos pueden estar incompletos o desactualizados y Ancla no los verifica.
- Se incorporaron pruebas unitarias de recursos territoriales y composición de la consulta Photon, incluyendo radio, coordenadas y categorías.
- No se encontró licencia ni contacto de soporte público. Sergio proporcionó los logotipos oficiales el 10/12/2026; se usan como PNG transparentes en la app y la web.

## Prioridades

| Área | Estado | Pendiente / condición |
|---|---|---|
| P0 ayuda urgente y onboarding | Implementado parcialmente | Verificar enlaces y recursos con profesionales y en territorios objetivo; pruebas con dispositivos reales |
| P0 privacidad local | AES-GCM y Keystore existentes; borrado explícito añadido | Revisión independiente de seguridad y pruebas de migración/recuperación |
| P0 directorio | Búsqueda directa a Photon para uso moderado y manual | Supervisar disponibilidad y volumen; migrar a servicio propio/proveedor con capacidad adecuada al crecer |
| P0 accesibilidad | Controles semánticos Compose y etiquetas visibles existentes | Auditoría completa TalkBack, tamaño de texto, contraste y navegación por teclado pendiente |
| P0 compilación | `assembleDebug` realizado | Reproducir en instalación limpia y completar matriz de aceptación |
| P0 pruebas | Comandos documentados en `docs/RELEASE_CHECKLIST.md` | Las pruebas de emulador/dispositivo real deben completarse antes de distribución |
| P0 web | Sitio estático y configuración Firebase preparados | Dominio, titularidad, textos legales y publicación no configurados |
| P1 crisis | Pantalla dedicada «Necesito ayuda ahora» con llamadas manuales, contactos, plan, refugio y ejercicios opcionales | Widget/accesos rápidos y pruebas amplias de accesibilidad pendientes |
| P1 refugio | Notas propias de texto, editar y borrar; límite 20, guardadas en el bloque cifrado | Fotos/audio pospuestos hasta implementar importación cifrada sin cachés/metadata; no se graba audio |
| P1 voz | Interfaz visual completa sigue disponible | Voz pospuesta porque no se ha verificado un TTS local y sin red en los dispositivos objetivo |
| P1 contenido | Fuentes enlazadas y carácter educativo indicado | Revisión por psicología/psiquiatría y usuarios con experiencia vivida pendiente |
| P2 institucional | Propuesta ética en documento | Sin marca blanca activa, acuerdos, ventas ni acceso a datos |
| P3 expansión | Pospuesta | Depende de validación, necesidades y recursos verificados |

## Verificación ejecutada para esta entrega

- `./gradlew.bat testDebugUnitTest lintDebug assembleDebug`: correcto con Gradle Wrapper 8.14.8.
- Tests: 3 correctos; validan configuración, fuentes y el estado de país no configurado.
- Lint: correcto; quedan avisos de dependencias/API por revisar, no errores.
- Emulador Android API 36: instalación y apertura correctas; onboarding limpio, selector de país y «Ayuda ahora» antes de configuración comprobados; al elegir España se ven 024 y 112.
- Emulador API 36: pantalla urgente dedicada y país sin configurar comprobados; al seleccionar España aparecen el marcador 112, la línea 024, alcance/fecha y enlaces oficiales. Se abrió el marcador con `ACTION_DIAL` y el número 112; no se inició ninguna llamada.
- Refugio: guardar una nota ficticia y recuperar su contenido tras cerrar y volver a abrir el proceso; no se probó importación de medios porque no está implementada.
- Logcat revisado tras la prueba; no se observó `FATAL EXCEPTION` de la app.
- No se hicieron pruebas de lectores de pantalla, accesibilidad completa, funcionamiento de llamadas reales ni establecimiento de Google Maps.
- APK debug de verificación: `app/build/outputs/apk/debug/app-debug.apk` (artefacto local ignorado por Git; no distribuir).
- En el cambio del 10/12/2026 se recuperó ADB con un AVD API 35. Se instaló la app, se comprobó el menú flotante y el logo PNG sobre fondo cálido; se abrió Google Maps con el centro y radio en el texto. La búsqueda en directorio y las fichas se comprobarán antes de cerrar esta revisión.

## Decisiones de seguridad

1. No mostrar un número por defecto para un país desconocido; la ayuda abre configuración y permite elegir/omitir.
2. No hacer llamadas desde la app: el marcador se abre para que la persona decida.
3. Las búsquedas de directorio solo se envían tras acción explícita. Photon recibe el texto de localidad o ubicación aproximada, radio y categorías, además de la IP de red. No enviar el plan ni otros datos personales de Ancla.
4. No publicar, firmar APK de release ni habilitar costes de Firebase.
5. Se usan los logotipos PNG transparentes proporcionados por Sergio y adaptados para el fondo cálido de la app.

## Bloqueos externos

- Validación clínica y territorial con profesionales y personas usuarias.
- Revisión jurídica de privacidad, regulación sanitaria, menores, textos y responsabilidad.
- Revisión de seguridad independiente, pruebas reales de dispositivo y prueba de actualización.
- APK release con firma de producción custodiada por Sergio; no se ha creado ni usado esa clave.
- Identidad del proyecto Firebase, dominio, contacto de soporte y publicación autorizada.
- Revisar vigencia de fuentes, condiciones de servicios y requisitos de Android antes de distribución.
