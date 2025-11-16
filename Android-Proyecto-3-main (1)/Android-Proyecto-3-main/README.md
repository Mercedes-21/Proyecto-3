# 📱 Cosméticos Mercy - Aplicación Android

## 📋 Descripción
Aplicación Android desarrollada con Java y SDK 30 siguiendo las mejores prácticas de desarrollo Android.

## 🛠️ Tecnologías Utilizadas
- **Lenguaje:** Java
- **SDK:** Android 30 (Android 11)
- **Min SDK:** API 21 (Android 5.0 Lollipop)
- **Target SDK:** API 30
- **Build System:** Gradle

## 📁 Estructura del Proyecto
```
Android-Proyecto-3/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml
│   │   │   ├── java/com/example/cosmeticos_mercy/
│   │   │   │   ├── MainActivity.java
│   │   │   │   └── docs/
│   │   │   │       └── GuiaAplicacionAndroid.md
│   │   │   └── res/
│   │   │       ├── layout/
│   │   │       │   └── activity_main.xml
│   │   │       ├── values/
│   │   │       │   ├── strings.xml
│   │   │       │   ├── colors.xml
│   │   │       │   └── themes.xml
│   │   │       └── drawable/
│   │   ├── test/
│   │   │   └── java/com/example/cosmeticos_mercy/
│   │   │       └── ExampleUnitTest.java
│   │   └── androidTest/
│   │       └── java/com/example/cosmeticos_mercy/
│   │           └── ExampleInstrumentedTest.java
│   └── build.gradle
├── build.gradle
└── settings.gradle
```

## 🚀 Características
- **Interfaz de Usuario:** Layout XML con LinearLayout
- **Componentes UI:** TextView, Button, EditText
- **Interactividad:** Eventos onClick, validación de entrada
- **Mensajes:** Toast para notificaciones
- **Testing:** Tests unitarios e instrumentados incluidos

## 📦 Dependencias
```gradle
dependencies {
    // AndroidX - Versiones compatibles con SDK 30
    implementation 'androidx.appcompat:appcompat:1.3.1'
    implementation 'com.google.android.material:material:1.4.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.0'
    
    // Testing
    testImplementation 'junit:junit:4.13.2'
    androidTestImplementation 'androidx.test.ext:junit:1.1.3'
    androidTestImplementation 'androidx.test.espresso:espresso-core:3.4.0'
}
```

> **Nota:** Se utilizan versiones específicas de las librerías AndroidX (appcompat:1.3.1, material:1.4.0) que son compatibles con compileSdk 30. Las versiones más recientes requieren compileSdk 31 o superior.

## 🔧 Configuración e Instalación

### Prerrequisitos
- Android Studio Arctic Fox o superior
- JDK 11
- Android SDK 30
- Dispositivo Android o Emulador con API 21+

### Pasos de Instalación

1. **Clonar o Abrir el Proyecto**
   ```bash
   cd C:\Users\aleja\AndroidStudioProjects\Android-Proyecto-3
   ```

2. **Abrir en Android Studio**
   - File → Open
   - Seleccionar la carpeta del proyecto
   - Esperar a que Gradle sincronice

3. **Sincronizar Gradle**
   ```
   File → Sync Project with Gradle Files
   ```

4. **Compilar el Proyecto**
   ```
   Build → Make Project
   ```
   O presiona `Ctrl + F9`

## ▶️ Ejecutar la Aplicación

### Opción 1: Emulador

1. **Crear AVD (Android Virtual Device)**
   - Tools → AVD Manager
   - Create Virtual Device
   - Seleccionar Pixel 4
   - Descargar Android 11.0 (API 30)
   - Finish

2. **Ejecutar**
   - Presionar `Shift + F10`
   - O hacer clic en el botón ▶️ Run

### Opción 2: Dispositivo Físico

1. **Habilitar Depuración USB** en el dispositivo
   - Configuración → Opciones de Desarrollador
   - Activar "Depuración por USB"

2. **Conectar** dispositivo por USB

3. **Verificar Conexión**
   ```bash
   adb devices
   ```

4. **Ejecutar** la aplicación (`Shift + F10`)

## 🧪 Testing

### Ejecutar Tests Unitarios
```bash
# Desde línea de comandos
gradlew test

# O en Android Studio:
# Click derecho en ExampleUnitTest.java → Run 'ExampleUnitTest'
```

### Ejecutar Tests Instrumentados
```bash
# Desde línea de comandos (con emulador/dispositivo conectado)
gradlew connectedAndroidTest

# O en Android Studio:
# Click derecho en ExampleInstrumentedTest.java → Run 'ExampleInstrumentedTest'
```

## 🐛 Depuración

### Logcat
Ver logs en tiempo real:
```
View → Tool Windows → Logcat
```
O presiona `Alt + 6`

### Debug Mode
Ejecutar en modo depuración:
```
Presiona Shift + F9
```

### Comandos ADB Útiles
```bash
# Ver dispositivos conectados
adb devices

# Instalar APK manualmente
adb install app-debug.apk

# Ver logs en tiempo real
adb logcat

# Limpiar datos de la app
adb shell pm clear com.example.cosmeticos_mercy

# Desinstalar app
adb uninstall com.example.cosmeticos_mercy
```

## 🎨 Funcionalidad Actual

La aplicación incluye una pantalla principal con:
- **TextView:** Muestra un saludo personalizado
- **EditText:** Campo para ingresar el nombre del usuario
- **Button:** Botón que actualiza el saludo con el nombre ingresado
- **Validación:** Verifica que el campo no esté vacío
- **Toast:** Muestra mensajes de bienvenida y error

## 📚 Documentación

Consulta la guía completa en:
```
app/src/main/java/com/example/cosmeticos_mercy/docs/GuiaAplicacionAndroid.md
```

Esta guía incluye:
- Instalación de Android Studio
- Configuración de SDK
- Creación de proyectos
- Estructura de archivos
- Depuración y testing
- Troubleshooting

## 🔄 Próximos Pasos

Funcionalidades planeadas:
- [ ] Navegación entre múltiples pantallas
- [ ] Base de datos SQLite
- [ ] Integración con API REST
- [ ] RecyclerView para listas
- [ ] Fragments para layouts complejos
- [ ] Persistencia con SharedPreferences

## 🆘 Troubleshooting

### Error: "Gradle sync failed"
```bash
File → Invalidate Caches / Restart
```

### Error: "Cannot resolve symbol R"
1. File → Invalidate Caches / Restart
2. Build → Clean Project
3. Build → Rebuild Project

### Error: "SDK not found"
1. Tools → SDK Manager
2. Instalar Android SDK 30
3. File → Sync Project with Gradle Files

## 📄 Licencia
Este proyecto es para fines educativos.

## 👥 Autor
Desarrollado como proyecto de aprendizaje Android

## 📞 Contacto
Para preguntas o sugerencias, consulta la documentación oficial de Android:
- https://developer.android.com/docs
- https://developer.android.com/courses

---

**Última actualización:** Noviembre 2025  
**Versión:** 1.0

