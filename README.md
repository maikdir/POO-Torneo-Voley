Sistema de Gestión de Torneo de Vóley Playa 2 vs 2

Descripción:

El sistema simula un torneo de vóley playa 2 vs 2 mediante un sistema de eliminación directa, administrando equipos, jugadores, partidos y sets, respetando las reglas básicas del deporte.

Características:

- Creación automática de 8 equipos.
- Dos jugadores titulares y un suplente opcional por equipo.
- Torneo por eliminación directa.
- Partidos al mejor de tres sets.
- Validación de reglas:
    - Sets a 21 puntos.
    - Set de desempate a 15 puntos.
    - Diferencia mínima de 2 puntos.
- Estadísticas individuales de los jugadores.
- Interfaz gráfica desarrollada con Swing.
- Avance manual entre partidos mediante el botón **Siguiente**.

Estructura del proyecto:

```
src/
├── Interface
├── Main
├── model
└── view
```

Paquetes; 

- Main: punto de entrada del programa.
- Model: lógica del torneo.
- Interface: interfaces implementadas por las clases del modelo.
- View: interfaz gráfica (`VentanaPartido`).

Diagrama UML:

El proyecto incluye el diagrama UML en el archivo "CampeonatoUML.jpeg", donde se representan las clases, interfaces y relaciones implementadas.

Ejecución:

1. Abrir el proyecto en IntelliJ IDEA.
2. Ejecutar la clase `Main`.
3. El torneo comenzará automáticamente.


Tecnologías utilizadas:

- Java
- Programación Orientada a Objetos (POO)
- Java Swing


Autor:

**Mailen Ruiz**