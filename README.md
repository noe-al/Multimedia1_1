# Aplicación Android en Kotlin

Este proyecto es una aplicación desarrollada con **Android Studio** utilizando el lenguaje **Kotlin**.  
La aplicación incluye una pantalla de inicio, una de perfil, un formulario con validaciones y una pantalla de confirmación donde se muestran los datos introducidos por el usuario.

---

## Instrucciones para abrir y ejecutar el proyecto

1. **Descargar el archivo ZIP** compartido del proyecto.  
2. **Descomprimir** el archivo ZIP en tu equipo (por ejemplo, en el Escritorio o en la carpeta de Documentos).  
3. **Abrir Android Studio.**  
4. En la pantalla inicial, seleccionar, buscar la carpeta del proyecto descomprimido y abrirla.  
5. Esperar a que Android Studio sincronice el proyecto (puede tardar unos minutos si es la primera vez).  
6. Conectar un **emulador** o un **dispositivo físico Android**.  
7. Pulsar el botón ▶️ **Run** (Ejecutar) para iniciar la aplicación.

---

## Estructura principal del proyecto

app/
├── manifests/
│ └── AndroidManifest.xml
│
├── kotlin+java/
│ └── com/example/act1_1/
│ ├── FormActivity.kt ← Contiene las validaciones del formulario
│ ├── MainActivity.kt
│ ├── PresentationActivity.kt
│ └── ResultadoActivity.kt
│
├── res/
│ ├── drawable/
│ │ ├── ic_launcher_background.xml
│ │ ├── ic_launcher_foreground.xml
│ │ ├── icono.png
│ │ └── icono_background.xml
│ │
│ ├── font/
│ │ └── (fuentes utilizadas, si las hay)
│ │
│ ├── layout/
│ │ ├── activity_form.xml
│ │ ├── activity_main.xml
│ │ ├── activity_presentation.xml
│ │ └── activity_resultado.xml
│ │
│ ├── mipmap/
│ ├── values/
│ │ ├── colors.xml
│ │ ├── strings.xml
│ │ └── themes.xml
│ │
│ └── xml/
│ └── (archivos de configuración opcionales)
│
└── Gradle Scripts/


---

## Funcionalidad y validaciones

La aplicación cuenta con una pantalla de formulario (`FormActivity.kt`) donde el usuario debe introducir su **nombre**, **correo electrónico** y **mensaje**.

### Validaciones implementadas:

- Si **alguno de los campos está vacío**, aparece el mensaje:  
  > "Por favor completa todos los campos"

- Si el **correo electrónico no tiene un formato válido**, aparece el mensaje:  
  > "Introduce un correo válido"

- Cuando todos los campos son válidos, los datos se envían a la siguiente pantalla (`ResultActivity`) donde se muestran los valores introducidos.

---

## Capturas de pantalla


| Pantalla | Descripción |
|-----------|--------------|
| ![Pantalla principal](capturas/pantallaInicio.png) | Pantalla de inicio |
| ![Presentacion](capturas/presentacion.png) | Pantalla de presentación |
| ![Formulario](capturas/formulario.png) | Formulario con validaciones |
| ![Resultado](capturas/resultado.png) | Pantalla de confirmación |

---

## Tecnologías utilizadas

- **Lenguaje:** Kotlin  
- **Entorno:** Android Studio  
- **Versión mínima de SDK:** 24  
- **Versión de compilación:** 34  

---

## Autor

Proyecto desarrollado por **Noé Alba**  
para la asignatura de *Programación multimedia y dispositivos móviles*.

---


