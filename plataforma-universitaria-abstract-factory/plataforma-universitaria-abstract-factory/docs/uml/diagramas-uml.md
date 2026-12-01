# Diagramas UML — Abstract Factory en la Plataforma Universitaria

Los diagramas están en **Mermaid** (GitHub y GitLab los renderizan al abrir este archivo) y,
en esta carpeta, también en **PlantUML** (`.puml`).

| Diagrama | Mermaid (este archivo) | PlantUML |
|---|---|---|
| Clases — portal por rol | sección 1 | `clases-portal.puml` |
| Clases — entorno de aprendizaje | sección 2 | `clases-aprendizaje.puml` |
| Secuencia — creación del portal | sección 3 | `secuencia-portal.puml` |
| Casos de uso | sección 4 | `casos-de-uso.puml` |

---

## 1. Diagrama de clases — Caso de uso 1: Portal según el rol

Roles del patrón: `FabricaPortal` = **AbstractFactory**; `FabricaPortalEstudiante/Docente/Administrativo` =
**ConcreteFactory**; `MenuPrincipal`, `PanelInicio`, `PoliticaAcceso` = **AbstractProduct**;
las 9 clases `Menu…`, `Panel…`, `PoliticaAcceso…` = **ConcreteProduct** (3 familias × 3 productos);
`PortalUniversitario` = **Client**.

```mermaid
classDiagram
    direction TB
    class FabricaPortal {
        <<interface>>
        +crearMenu() MenuPrincipal
        +crearPanel() PanelInicio
        +crearPolitica() PoliticaAcceso
    }
    class FabricaPortalEstudiante
    class FabricaPortalDocente
    class FabricaPortalAdministrativo

    class MenuPrincipal {
        <<interface>>
        +obtenerRol() String
        +obtenerOpciones() List~String~
    }
    class PanelInicio {
        <<interface>>
        +obtenerRol() String
        +renderizar(nombreUsuario) String
    }
    class PoliticaAcceso {
        <<interface>>
        +obtenerRol() String
        +puedeAcceder(modulo) boolean
    }

    class MenuEstudiante
    class MenuDocente
    class MenuAdministrativo
    class PanelEstudiante
    class PanelDocente
    class PanelAdministrativo
    class PoliticaAccesoEstudiante
    class PoliticaAccesoDocente
    class PoliticaAccesoAdministrativo

    class PortalUniversitario {
        -menu MenuPrincipal
        -panel PanelInicio
        -politica PoliticaAcceso
        +iniciarSesion(nombreUsuario) String
        +intentarAcceder(modulo) String
    }
    class SelectorDePortal {
        +obtenerFabrica(rol RolUsuario) FabricaPortal$
    }

    FabricaPortal <|.. FabricaPortalEstudiante
    FabricaPortal <|.. FabricaPortalDocente
    FabricaPortal <|.. FabricaPortalAdministrativo

    MenuPrincipal <|.. MenuEstudiante
    MenuPrincipal <|.. MenuDocente
    MenuPrincipal <|.. MenuAdministrativo
    PanelInicio <|.. PanelEstudiante
    PanelInicio <|.. PanelDocente
    PanelInicio <|.. PanelAdministrativo
    PoliticaAcceso <|.. PoliticaAccesoEstudiante
    PoliticaAcceso <|.. PoliticaAccesoDocente
    PoliticaAcceso <|.. PoliticaAccesoAdministrativo

    FabricaPortalEstudiante ..> MenuEstudiante : crea
    FabricaPortalEstudiante ..> PanelEstudiante : crea
    FabricaPortalEstudiante ..> PoliticaAccesoEstudiante : crea
    FabricaPortalDocente ..> MenuDocente : crea
    FabricaPortalDocente ..> PanelDocente : crea
    FabricaPortalDocente ..> PoliticaAccesoDocente : crea
    FabricaPortalAdministrativo ..> MenuAdministrativo : crea
    FabricaPortalAdministrativo ..> PanelAdministrativo : crea
    FabricaPortalAdministrativo ..> PoliticaAccesoAdministrativo : crea

    PortalUniversitario ..> FabricaPortal : usa
    PortalUniversitario ..> MenuPrincipal : usa
    PortalUniversitario ..> PanelInicio : usa
    PortalUniversitario ..> PoliticaAcceso : usa
    SelectorDePortal ..> FabricaPortal : elige
```

---

## 2. Diagrama de clases — Caso de uso 2: Entorno de aprendizaje

Dos familias (**PRESENCIAL** y **EN LÍNEA**) con tres productos cada una.

```mermaid
classDiagram
    direction TB
    class FabricaEntornoAprendizaje {
        <<interface>>
        +crearSala() SalaDeClase
        +crearEvaluacion() Evaluacion
        +crearControlAsistencia() ControlAsistencia
    }
    class FabricaEntornoPresencial
    class FabricaEntornoEnLinea

    class SalaDeClase {
        <<interface>>
        +obtenerModalidad() String
        +iniciarClase(materia) String
    }
    class Evaluacion {
        <<interface>>
        +obtenerModalidad() String
        +obtenerDuracionMinutos() int
        +aplicar(materia) String
    }
    class ControlAsistencia {
        <<interface>>
        +obtenerModalidad() String
        +registrar(estudiante) String
    }

    class AulaFisica
    class AulaVirtual
    class ExamenEnPapel
    class ExamenEnLinea
    class AsistenciaPorLista
    class AsistenciaPorConexion

    class ServicioDeClase {
        -sala SalaDeClase
        -evaluacion Evaluacion
        -asistencia ControlAsistencia
        +impartirClase(materia, estudiantes) List~String~
    }

    FabricaEntornoAprendizaje <|.. FabricaEntornoPresencial
    FabricaEntornoAprendizaje <|.. FabricaEntornoEnLinea
    SalaDeClase <|.. AulaFisica
    SalaDeClase <|.. AulaVirtual
    Evaluacion <|.. ExamenEnPapel
    Evaluacion <|.. ExamenEnLinea
    ControlAsistencia <|.. AsistenciaPorLista
    ControlAsistencia <|.. AsistenciaPorConexion

    FabricaEntornoPresencial ..> AulaFisica : crea
    FabricaEntornoPresencial ..> ExamenEnPapel : crea
    FabricaEntornoPresencial ..> AsistenciaPorLista : crea
    FabricaEntornoEnLinea ..> AulaVirtual : crea
    FabricaEntornoEnLinea ..> ExamenEnLinea : crea
    FabricaEntornoEnLinea ..> AsistenciaPorConexion : crea

    ServicioDeClase ..> FabricaEntornoAprendizaje : usa
    ServicioDeClase ..> SalaDeClase : usa
    ServicioDeClase ..> Evaluacion : usa
    ServicioDeClase ..> ControlAsistencia : usa
```

---

## 3. Diagrama de secuencia — creación del portal del docente

```mermaid
sequenceDiagram
    actor Cliente as AplicacionDemo
    participant S as SelectorDePortal
    participant F as FabricaPortalDocente
    participant P as PortalUniversitario

    Cliente->>S: obtenerFabrica(DOCENTE)
    S-->>Cliente: FabricaPortalDocente
    Cliente->>P: new PortalUniversitario(fabrica)
    P->>F: crearMenu()
    F-->>P: MenuDocente
    P->>F: crearPanel()
    F-->>P: PanelDocente
    P->>F: crearPolitica()
    F-->>P: PoliticaAccesoDocente
    P->>P: verificar que los 3 productos son del mismo rol
    Cliente->>P: iniciarSesion("Ana López")
    P-->>Cliente: panel + menú del rol DOCENTE
    Cliente->>P: intentarAcceder("USUARIOS")
    P-->>Cliente: Acceso DENEGADO
```

---

## 4. Diagrama de casos de uso

```mermaid
flowchart LR
    Estudiante([Estudiante])
    Docente([Docente])
    Admin([Personal administrativo])

    subgraph Plataforma["Plataforma Universitaria"]
        CU1(Iniciar sesión en el portal)
        CU1a(Ver menú y panel del rol)
        CU1b(Entrar a un módulo según permisos)
        CU2(Impartir una clase)
        CU2a(Modalidad presencial)
        CU2b(Modalidad en línea)
        CU2c(Registrar asistencia)
        CU2d(Aplicar evaluación)
    end

    Estudiante --> CU1
    Docente --> CU1
    Admin --> CU1
    Docente --> CU2
    CU1 -. incluye .-> CU1a
    CU1 -. incluye .-> CU1b
    CU2 -. incluye .-> CU2c
    CU2 -. incluye .-> CU2d
    CU2a -. extiende .-> CU2
    CU2b -. extiende .-> CU2
```
