# Casos de uso implementados

Ambos casos de uso pertenecen a la temática del proyecto personal: **plataforma universitaria**.

## Caso de uso 1 — Portal según el rol (3 familias × 3 productos)

| Campo | Detalle |
|---|---|
| **Actor** | Estudiante, docente y personal administrativo |
| **Objetivo** | Mostrar a cada persona el menú, el panel de inicio y los permisos propios de su rol |
| **Flujo principal** | 1. `SelectorDePortal.obtenerFabrica(rol)` elige la fábrica de la familia. 2. `PortalUniversitario` pide a la fábrica el menú, el panel y la política. 3. `iniciarSesion(nombre)` muestra panel y menú. 4. `intentarAcceder(modulo)` concede o deniega según la política. |
| **Reglas de negocio** | Estudiante: INSCRIPCION, BOLETA, BIBLIOTECA. Docente: LISTAS, CAPTURA_CALIFICACIONES, BIBLIOTECA. Administrativo: USUARIOS, REPORTES, INSCRIPCION. El nombre del módulo no distingue mayúsculas ni espacios. |
| **Flujos alternos** | Rol nulo → `IllegalArgumentException`. Fábrica nula → `NullPointerException`. Fábrica que mezcla roles → `IllegalStateException`. |
| **Clases** | `portal/` |

## Caso de uso 2 (a elección) — Entorno de aprendizaje (2 familias × 3 productos)

Se eligió porque una clase universitaria necesita herramientas coherentes según la modalidad: no tiene
sentido un aula virtual con lista de asistencia impresa.

| Campo | Detalle |
|---|---|
| **Actor** | Docente |
| **Objetivo** | Impartir una clase con sala, asistencia y evaluación de la misma modalidad |
| **Flujo principal** | 1. El cliente elige `FabricaEntornoPresencial` o `FabricaEntornoEnLinea`. 2. `ServicioDeClase` crea sala, evaluación y control de asistencia. 3. `impartirClase(materia, estudiantes)` inicia la sala, registra la asistencia de cada estudiante y aplica la evaluación. |
| **Reglas de negocio** | Evaluación presencial: 90 min en papel. En línea: 60 min en plataforma. Los tres productos deben tener la misma modalidad. |
| **Flujos alternos** | Materia vacía, lista de estudiantes vacía o nula → `IllegalArgumentException`. Fábrica nula → `NullPointerException`. Fábrica que mezcla modalidades → `IllegalStateException`. |
| **Clases** | `aprendizaje/` |

## Trazabilidad con las pruebas (`PruebasAbstractFactory`)

| Regla | Prueba |
|---|---|
| Cada fábrica crea su familia completa | `fabricasPortalProducenSuRol`, `familiaPresencialCoherente`, `familiaEnLineaCoherente`, `fabricasEntornoProducenClasesConcretas` |
| Selección de la fábrica por rol | `selectorEntregaFabricaCorrecta`, `selectorRechazaRolNulo` |
| Contenido distinto por familia | `menusDistintosPorRol`, `panelIncluyeNombre`, `evaluacionesDuranDistinto` |
| Permisos por rol | `politicasRestringenPorRol`, `politicaNormalizaModulo` |
| Uso del portal por el cliente | `portalMuestraMenuYAccesos` |
| Uso del servicio de clase | `claseConEntornoPresencial`, `claseConEntornoEnLinea` |
| Protección contra familias mezcladas | `portalDetectaMezclaDeRoles`, `servicioRechazaFamiliaMezclada` |
| Validaciones de entrada | `portalRechazaFabricaNula`, `servicioRechazaFabricaNula`, `servicioValidaDatos` |
| Objetos nuevos en cada llamada | `fabricaCreaInstanciasNuevas` |
