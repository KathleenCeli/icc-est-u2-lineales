# Estructuras de datos lineales

**Proyecto:** `icc-est-u2-lineales`  
**Integrante:** Kathleen Celi

## Descripción

Proyecto de implementación de estructuras de datos lineales en Java.
Organiza ejemplos de clase, demostraciones guiadas y ejercicios prácticos de
pilas (`stacks`) siguiendo una arquitectura modular por paquetes.

## Organización del proyecto

```text
src/
├── App.java
├── modelo/
│   └── Persona.java
└── stacks/
    ├── StacksEjemplos.java
    ├── demos/
    │   ├── StacksDemos.java
    │   ├── StackDemo1.java
    │   ├── StackDemo2.java
    │   └── StackDemo3.java
    └── exercises/
        ├── StacksEjercicios.java
        └── StackEjercicio1.java
```

## Componentes

| Componente | Responsabilidad |
|---|---|
| `App.java` | Punto de entrada del proyecto; instancia `StacksDemos`. |
| `modelo/` | Modelos de datos compartidos (`Persona.java`). |
| `stacks/` | Implementaciones, ejemplos y aplicaciones de pilas. |
| `demos/` | Demostraciones guiadas del material teórico (`StackDemo1`, `StackDemo2`, `StackDemo3`). |
| `exercises/` | Soluciones de ejercicios prácticos. |
| `StacksEjemplos.java` | Ejemplos desarrollados en clase. |
| `StacksDemos.java` | Coordinación y ejecución de las tres demostraciones guiadas. |
| `StacksEjercicios.java` | Coordinación de los ejercicios. |

## Ejecución

`App.java` constituye el único punto de entrada del proyecto.

La clase coordinadora `StacksDemos` ejecuta mediante `run()` las tres demostraciones guiadas implementadas en archivos independientes (`StackDemo1`, `StackDemo2` y `StackDemo3`), sin definir métodos `main` adicionales.

## Modelos compartidos

El paquete `modelo` contiene las clases reutilizables por las diferentes estructuras de datos.

```java
public record Persona(int id, String nombre, int edad) {}
```

## Material de referencia

- [Pilas en Java](https://pablot18.github.io/icc-mat-estructura_datos/03-data-structures/3.1.1-stacks/java/index.html)