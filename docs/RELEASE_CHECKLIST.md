# Checklist de compilación y publicación

## Estado actual

- [x] APK debug generado y ejecutado en el emulador local para prueba interna.
- [ ] No hay release firmado de producción.
- [ ] No distribuir APK de depuración.
- [ ] Firma de producción, paquete, certificado y versionado deben quedar bajo control de Sergio.
- [ ] Validación clínica, privacidad, seguridad y pruebas de dispositivo real están pendientes.
- [ ] No publicar web ni activar facturación Firebase.

## Verificación local

Desde la raíz, con Android SDK 36 y JDK 17:

```powershell
./gradlew testDebugUnitTest
./gradlew lintDebug
./gradlew assembleDebug
```

Revisar el resultado de cada comando; la existencia de tareas de test no implica que haya casos de prueba. Instalar el APK debug solo en dispositivos de prueba autorizados. No subir datos personales a logs ni capturas.

## Antes de generar un release

- [ ] Revisión de dependencias, manifiesto, permisos y seguridad independiente.
- [ ] Prueba funcional completa en emulador y Android real, tamaños ampliados y TalkBack.
- [ ] Prueba de inicio en frío, proceso reiniciado, onboarding omitido, modo avión y ausencia de telefonía.
- [ ] Verificación de cada línea y cobertura territorial con fuente oficial vigente.
- [ ] Probar actualización desde versión anterior con datos ficticios y confirmar conservación del cifrado.
- [ ] Profesional revisa contenidos; revisión legal/regulatoria y privacidad concluida.
- [ ] Resolver nombre de dominio, contacto de soporte, identidad visual oficial y licencia.
- [ ] Crear y custodiar una clave de release fuera del repositorio; documentar recuperación segura.
- [ ] Crear APK release no depurable, verificar firma con `apksigner`, huella, paquete y versión.
- [ ] Calcular SHA-256 del archivo y generar manifiesto de versión con tamaño, fecha y cambios.
- [ ] Probar instalación/actualización y comprobar que el enlace sirve el archivo APK esperado.
- [ ] Revisar requisitos actuales de Android Developer Verification y distribución directa.
- [ ] Publicación humana autorizada y plan de reversión.

## Referencias

- Firma Android: https://developer.android.com/studio/publish/app-signing
- Verificación Android: https://developer.android.com/developer-verification
