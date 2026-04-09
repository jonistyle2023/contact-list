# Agenda de contactos

---
Desarrollo de una aplicación de escritorio con interfaz gráfica orientada a la gestión de una **agenda de Contactos**.

>[!IMPORTANT] 
> 
>Dependencias:
> 
> - Java JDK
> - Java FX 25
> - SceneBuilder

Si usas InteliJ no lo corras como Java Application normal sino con Maven:

```bash
mvn clean javafx:run
```

## Tecnologías y Configuración (`pom.xml` y `App.java`)

----

- **Lenguaje y Framework:** Se utiliza **Java 11** junto con **JavaFX 25** para construir la interfaz visual.
- **Gestor de dependencias:** Usa Maven, lo cual es excelente para mejorar las librerías de JavaFX y compilar el proyecto estructuradamente.
- **Punto de entrada:** La clase `App.java` inicia la aplicación con una ventana de 610x410 píxeles, lo cual no se puede redimensionar (`stage.setResizable(false)`). Al arrancar, carga una pantalla inicial llamada `principal.fxml`.

## Arquitectura de Software

---

El proyecto cuenta con una clara separación de responsabilidades, siguiendo el patrón MVC (Modelo-Vista-Controlador).

- **Modelos (`Contacto.java` y `Telefono.java`):** Definen los datos de la aplicación.
  - Un `contacto` tiene una cédula, nombres, dirección y puede tener múltiples teléfonos (está asociado a un `ArrayList` de objetos `Telefono`).
  - Un `Telefono` guarda la información de la `operadora` (por ejemplo, Claro, Movistar o CNT) y el `número`.
- **Vistas (`contactos.fxml`)**: Es el diseño visual. Tienes un formulario para gestionar un contacto que incluye campos para la Cédula, Nombres, Dirección (usando un área de texto más grande) y un CheckBox para "Validar" (Para verificar que la cédula sea correcta o los datos estén completos). También incluye botones con íconos para "Grabar" y "Cerrar".
- **Controladores (`ContactosController`, `TelefonosController`)**: Son el "cerebro" detrás de las pantallas. Hasta ahora, el controlador de teléfonos tiene la función `acc_cerrar` que te devuelve a la pantalla principal. La vista de contactos hace referencia a un ContactosController que manejará el guardado (`acc_grabar`).
