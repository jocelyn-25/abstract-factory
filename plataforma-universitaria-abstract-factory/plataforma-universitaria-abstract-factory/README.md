# Plataforma Universitaria — Patrón Abstract Factory (Java)

Proyecto de la materia de **Patrones de Diseño**. Implementa el patrón creacional
**Abstract Factory (Fábrica Abstracta)** con la temática de una **plataforma universitaria**,
mediante dos casos de uso:

1. **Portal según el rol** — 3 familias (estudiante, docente, administrativo) × 3 productos (menú, panel, política de acceso).
2. **Entorno de aprendizaje** (caso a elección) — 2 familias (presencial, en línea) × 3 productos (sala, evaluación, control de asistencia).

Todo el código, comentarios, variables y textos están en **español**. El proyecto usa solo el JDK
(sin Maven ni librerías externas).

> **Nota sobre el nombre:** el patrón GoF se llama *Abstract Factory*; no existe un patrón llamado
> «Abstract Method».

## Requisitos

- JDK 17 o superior (probado con OpenJDK 21).
- Bash (Linux, macOS o Git Bash en Windows) para el flujo agéntico.

## Ejecución rápida

```bash
# Flujo agéntico completo: analiza, compila, prueba, ejecuta la demo y verifica la documentación
bash scripts/flujo_agentico.sh
```

Ejecución manual paso a paso:

```bash
mkdir -p salida/clases
javac -encoding UTF-8 -d salida/clases $(find src -name "*.java")

# Pruebas automáticas (termina con código 1 si alguna falla)
java -cp salida/clases edu.plataforma.abstractfactory.PruebasAbstractFactory

# Demostración de ambos casos de uso
java -cp salida/clases edu.plataforma.abstractfactory.aplicacion.AplicacionDemo
```

## Estructura de archivos

```
plataforma-universitaria-abstract-factory/
├── README.md                          ← este archivo
├── .gitignore                         ← ignora la carpeta generada «salida/»
├── scripts/
│   └── flujo_agentico.sh              ← flujo agéntico: analizar → compilar → probar → demo → documentar → informe
├── src/
│   ├── main/java/edu/plataforma/abstractfactory/
│   │   ├── portal/                    ← CASO DE USO 1 (19 clases)
│   │   │   ├── RolUsuario.java                      (enum: ESTUDIANTE, DOCENTE, ADMINISTRATIVO)
│   │   │   ├── FabricaPortal.java                   (Fábrica abstracta)
│   │   │   ├── FabricaPortalEstudiante / Docente / Administrativo.java   (Fábricas concretas)
│   │   │   ├── MenuPrincipal.java, PanelInicio.java, PoliticaAcceso.java (Productos abstractos)
│   │   │   ├── MenuEstudiante / Docente / Administrativo.java            (Productos concretos)
│   │   │   ├── PanelEstudiante / Docente / Administrativo.java           (Productos concretos)
│   │   │   ├── PoliticaAccesoEstudiante / Docente / Administrativo.java  (Productos concretos)
│   │   │   ├── SelectorDePortal.java                (elige la fábrica según el rol; único switch)
│   │   │   └── PortalUniversitario.java             (Cliente)
│   │   ├── aprendizaje/               ← CASO DE USO 2 (13 clases)
│   │   │   ├── FabricaEntornoAprendizaje.java       (Fábrica abstracta)
│   │   │   ├── FabricaEntornoPresencial.java        (Fábrica concreta)
│   │   │   ├── FabricaEntornoEnLinea.java           (Fábrica concreta)
│   │   │   ├── SalaDeClase.java, Evaluacion.java, ControlAsistencia.java  (Productos abstractos)
│   │   │   ├── AulaFisica.java, ExamenEnPapel.java, AsistenciaPorLista.java            (familia presencial)
│   │   │   ├── AulaVirtual.java, ExamenEnLinea.java, AsistenciaPorConexion.java        (familia en línea)
│   │   │   └── ServicioDeClase.java                 (Cliente)
│   │   └── aplicacion/
│   │       └── AplicacionDemo.java                  (demuestra ambos casos de uso)
│   └── test/java/edu/plataforma/abstractfactory/
│       └── PruebasAbstractFactory.java              (20 pruebas automáticas, sin dependencias)
├── docs/
│   ├── patron-abstract-factory.md     ← definición conceptual del patrón
│   ├── casos-de-uso.md                ← ambos casos de uso y trazabilidad con las pruebas
│   ├── flujo-agentico.md              ← explicación del flujo agéntico
│   ├── infografia-abstract-factory.svg ← infografía del patrón (vectorial)
│   ├── infografia-abstract-factory.png ← infografía del patrón (imagen)
│   └── uml/
│       ├── diagramas-uml.md           ← clases, secuencia y casos de uso (Mermaid, se ven en GitHub)
│       ├── clases-portal.puml
│       ├── clases-aprendizaje.puml
│       ├── secuencia-portal.puml
│       └── casos-de-uso.puml
└── salida/                            ← se genera al ejecutar (clases, resultados, informe)
```

## Cómo se aplica el patrón

| Rol del patrón | Portal | Entorno de aprendizaje |
|---|---|---|
| Fábrica abstracta | `FabricaPortal` | `FabricaEntornoAprendizaje` |
| Fábricas concretas | `FabricaPortalEstudiante`, `…Docente`, `…Administrativo` | `FabricaEntornoPresencial`, `FabricaEntornoEnLinea` |
| Productos abstractos | `MenuPrincipal`, `PanelInicio`, `PoliticaAcceso` | `SalaDeClase`, `Evaluacion`, `ControlAsistencia` |
| Cliente | `PortalUniversitario` | `ServicioDeClase` |

Ejemplo de uso (el cliente no cambia, solo la fábrica):

```java
FabricaEntornoAprendizaje fabrica = new FabricaEntornoEnLinea();   // se elige la familia una vez
ServicioDeClase servicio = new ServicioDeClase(fabrica);
servicio.impartirClase("Patrones de Diseño", List.of("Ana López", "Luis Ramírez"));
// Sala virtual + asistencia por conexión + examen en línea, siempre coherentes entre sí.
```

Más detalle: [`docs/patron-abstract-factory.md`](docs/patron-abstract-factory.md) y la
[infografía](docs/infografia-abstract-factory.png).

## Documentación

| Documento | Contenido |
|---|---|
| [`docs/patron-abstract-factory.md`](docs/patron-abstract-factory.md) | Definición, problema, estructura, matriz de familias, ventajas y desventajas |
| [`docs/casos-de-uso.md`](docs/casos-de-uso.md) | Actores, flujos, reglas de negocio y trazabilidad con las pruebas |
| [`docs/uml/diagramas-uml.md`](docs/uml/diagramas-uml.md) | Diagramas UML de clases, secuencia y casos de uso |
| [`docs/flujo-agentico.md`](docs/flujo-agentico.md) | Etapas ("agentes") del flujo automatizado |
| [`docs/infografia-abstract-factory.png`](docs/infografia-abstract-factory.png) | Infografía conceptual del patrón |

## Pruebas

`PruebasAbstractFactory` ejecuta 20 pruebas: cada fábrica produce una familia coherente, el selector
entrega la fábrica correcta, los menús y permisos difieren por rol, las modalidades presencial y en línea
usan herramientas propias y los clientes **rechazan fábricas defectuosas que mezclan familias**.
Resultado esperado: `Resumen: 20 pruebas, 20 correctas, 0 fallidas.`

## Cómo extender el proyecto

- **Nueva familia (por ejemplo, entorno HÍBRIDO):** crear `AulaHibrida`, `ExamenHibrido`,
  `AsistenciaHibrida` y `FabricaEntornoHibrido implements FabricaEntornoAprendizaje`.
  `ServicioDeClase` no cambia.
- **Nuevo rol (por ejemplo, EGRESADO):** crear sus tres productos y `FabricaPortalEgresado`, agregar el valor
  al enum `RolUsuario` y un caso en `SelectorDePortal`.
- **Nuevo tipo de producto (por ejemplo, `Calendario`):** es la desventaja conocida del patrón: hay que
  agregar un método a la fábrica abstracta y a **todas** las fábricas concretas.

## Subir el proyecto al repositorio

```bash
git init
git add .
git commit -m "Abstract Factory: portal por rol y entorno de aprendizaje"
git branch -M main
git remote add origin <URL-DE-TU-REPOSITORIO>
git push -u origin main
```
