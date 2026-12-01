# Patrón de diseño: Abstract Factory (Fábrica Abstracta)

> Infografía visual: [`infografia-abstract-factory.svg`](infografia-abstract-factory.svg) (también en `.png`).

## Definición conceptual

**Abstract Factory** es un patrón de diseño **creacional** que proporciona una interfaz para crear
**familias de objetos relacionados o dependientes**, sin especificar sus clases concretas.

- **Categoría:** creacional (GoF).
- **Intención:** garantizar que los productos que se usan juntos sean siempre **compatibles entre sí**.
- **Idea clave:** en lugar de un método que crea *un* producto, hay una fábrica con **un método de
  creación por cada tipo de producto**; cada fábrica concreta crea **toda una familia**.

> Nota: el patrón se llama *Abstract Factory* (Fábrica Abstracta). No existe un patrón GoF llamado
> «Abstract Method»; el que sigue a Builder entre los creacionales es este.

## Problema que resuelve

Cuando varios productos deben usarse juntos (aula virtual + examen en línea + asistencia por conexión),
si el cliente los crea uno a uno con `new` puede **mezclar** productos de familias distintas
(aula física con examen en línea) y queda acoplado a las clases concretas.

## Estructura (participantes)

| Rol | Descripción | Caso 1: Portal por rol | Caso 2: Entorno de aprendizaje |
|---|---|---|---|
| **Fábrica abstracta** | Interfaz con un método de creación por tipo de producto | `FabricaPortal` | `FabricaEntornoAprendizaje` |
| **Fábricas concretas** | Una por familia; crean todos sus productos | `FabricaPortalEstudiante`, `…Docente`, `…Administrativo` | `FabricaEntornoPresencial`, `FabricaEntornoEnLinea` |
| **Productos abstractos** | Una interfaz por tipo de producto | `MenuPrincipal`, `PanelInicio`, `PoliticaAcceso` | `SalaDeClase`, `Evaluacion`, `ControlAsistencia` |
| **Productos concretos** | Implementaciones de cada familia | 9 clases (3 familias × 3 productos) | 6 clases (2 familias × 3 productos) |
| **Cliente** | Usa solo las interfaces | `PortalUniversitario` | `ServicioDeClase` |

### Matriz de familias × productos (caso 2)

| | Familia PRESENCIAL | Familia EN LÍNEA |
|---|---|---|
| `SalaDeClase` | `AulaFisica` | `AulaVirtual` |
| `Evaluacion` | `ExamenEnPapel` (90 min) | `ExamenEnLinea` (60 min) |
| `ControlAsistencia` | `AsistenciaPorLista` | `AsistenciaPorConexion` |

## ¿Cuándo usarlo?

- Cuando el sistema debe funcionar con **varias familias** de productos (roles, modalidades, temas, plataformas).
- Cuando los productos de una familia **deben usarse juntos** y no se pueden mezclar.
- Cuando se quiere ocultar las clases concretas y exponer solo interfaces.

## Ventajas y desventajas

| Ventajas | Desventajas |
|---|---|
| Garantiza la compatibilidad de los productos de una familia | Muchas interfaces y clases (familias × productos) |
| Bajo acoplamiento: el cliente solo conoce interfaces | Agregar un **tipo de producto** nuevo obliga a modificar todas las fábricas |
| Cambiar de familia = cambiar de fábrica | Puede ser excesivo si solo hay una familia |
| Abierto/cerrado para **familias** nuevas (sin tocar el cliente) | |

## Protección adicional implementada

Como Java no impide escribir una fábrica defectuosa que mezcle familias, los clientes
(`PortalUniversitario` y `ServicioDeClase`) **verifican la coherencia** de lo que reciben y lanzan
`IllegalStateException` si los productos no pertenecen a la misma familia. Esto está cubierto por pruebas.

## Diferencias con otros patrones

- **Abstract Factory vs. Factory Method:** Factory Method crea **un** producto mediante herencia;
  Abstract Factory crea **familias** de productos (normalmente con varios métodos fábrica).
- **Abstract Factory vs. Builder:** Abstract Factory entrega los productos **de inmediato**;
  Builder los arma **paso a paso**.

## Dónde está el único `switch`

`SelectorDePortal.obtenerFabrica(RolUsuario)` es el único lugar que decide la familia según el rol.
Todo el resto del código recibe la fábrica ya elegida: ese es el punto de configuración del patrón.
