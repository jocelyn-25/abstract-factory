# Flujo agéntico

Un **flujo agéntico** divide el trabajo en etapas especializadas ("agentes") que se ejecutan en
orden, cada una con una responsabilidad clara, y donde **una etapa solo comienza si la anterior
tuvo éxito**. Aquí se implementa de dos formas complementarias.

## 1. Flujo automatizado y ejecutable

El script [`scripts/flujo_agentico.sh`](../scripts/flujo_agentico.sh) ejecuta de punta a punta:

```mermaid
flowchart LR
    A[1. Analista<br/>verifica estructura] --> B[2. Desarrollador<br/>compila]
    B --> C[3. Probador<br/>pruebas automáticas]
    C --> D[4. Demostrador<br/>ejecuta la demo]
    D --> E[5. Documentador<br/>verifica docs, UML, infografía]
    E --> F[6. Reportero<br/>salida/informe-flujo.md]
    A -. falla .-> X((Detener))
    B -. falla .-> X
    C -. falla .-> X
    D -. falla .-> X
    E -. falla .-> X
```

| # | Agente | Responsabilidad | Evidencia que produce |
|---|---|---|---|
| 1 | Analista | Comprueba que existan carpetas y archivos clave | Conteo de archivos `.java` |
| 2 | Desarrollador | Compila todo el código con codificación UTF-8 | `salida/clases/` |
| 3 | Probador | Ejecuta `PruebasAbstractFactory` (código de salida ≠ 0 si algo falla) | `salida/resultado-pruebas.txt` |
| 4 | Demostrador | Ejecuta `AplicacionDemo`, comprueba que muestre ambos casos de uso y el error controlado | `salida/resultado-demo.txt` |
| 5 | Documentador | Verifica que existan documentación, UML e infografía | Lista de archivos presentes |
| 6 | Reportero | Resume el resultado de cada etapa | `salida/informe-flujo.md` |

Ejecución:

```bash
bash scripts/flujo_agentico.sh
```

## 2. Flujo agéntico para construir nuevos casos de uso

Para sumar un caso de uso nuevo con Abstract Factory se recomienda recorrer estos roles/pasos:

1. **Analista:** describir el caso de uso en `docs/casos-de-uso.md` (actor, objetivo, flujo, reglas).
2. **Arquitecto:** identificar los roles del patrón (fábrica abstracta, fábricas concretas,
   productos abstractos, productos concretos, cliente) y las familias y dibujar el UML en `docs/uml/`.
3. **Desarrollador:** crear las interfaces de producto, la fábrica abstracta, las fábricas concretas,
   los productos de cada familia y el cliente, todo comentado en español.
4. **Probador:** agregar pruebas en `PruebasAbstractFactory` (familia coherente, validaciones, familias mezcladas).
5. **Documentador:** actualizar README, UML y tabla de trazabilidad.
6. **Verificador:** ejecutar `scripts/flujo_agentico.sh`; solo se entrega si termina sin errores.
