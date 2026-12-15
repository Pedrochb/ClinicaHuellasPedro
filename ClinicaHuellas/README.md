# Clínica Huellas

Aplicación de escritorio JavaFX para gestionar las mascotas de una clínica veterinaria y sus visitas.
Los datos viven solo en memoria (no hay base de datos ni ficheros): al arrancar se cargan unos datos de ejemplo
(7 mascotas, 4 especies, 18 visitas) y los cambios se pierden al cerrar.

## Ventanas

| Ventana | Historias |
|---|---|
| Principal (`main-view.fxml`) | H1 listado, H2 búsqueda y filtro por especie, H3 baja con confirmación, H4 resumen, H8 totales |
| Alta de mascota (`alta-view.fxml`) | H5 alta con validación |
| Ficha de mascota (`ficha-view.fxml`) | H6 ficha e historial, H7 registrar visita |

## Estructura

```
ClinicaHuellas
├── pom.xml                 javafx-controls y javafx-fxml
└── src/main
    ├── java/cesur/dam/huellas
    │   ├── Launcher.java            main que se ejecuta
    │   ├── AppHuellas.java          extends Application: icono, Stage y primera ventana
    │   ├── common                   AppContext, SceneNavigator, Dialogos (Alert), Formato
    │   ├── controllers              MainController, AltaController, FichaController
    │   ├── models                   Mascota, Visita (relación 1:N)
    │   └── service                  ClinicaService (datos en memoria y lógica)
    └── resources/cesur/dam/huellas
        ├── style.css                manual de estilo
        ├── logo.png, icono.png      logo «Clinica Huellas»
        └── views                    cabecera-view (común, con fx:include), main, alta, ficha
```

## Ejecución

Requiere JDK 21 o superior y Maven. Sin `module-info.java`: se ejecuta siempre `Launcher`.

```
mvn javafx:run
```

o, en el IDE, ejecutar la clase `cesur.dam.huellas.Launcher`.

## Manual de estilo

Verde `#2E7D6B` (cabeceras y botones principales), naranja `#F28C28` (acciones destacadas y elemento seleccionado),
títulos 22 pt negrita, subtítulos 16 pt, texto 14 pt, misma fuente en todo. Todo está en `style.css`.
El nombre del alumno y el logo están en `cabecera-view.fxml`, que se incluye en las tres ventanas.
