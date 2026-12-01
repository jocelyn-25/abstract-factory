#!/usr/bin/env bash
# =============================================================================
# FLUJO AGÉNTICO — Plataforma Universitaria · Patrón Abstract Factory
#
# Orquesta, en orden, a los "agentes" (etapas automatizadas) del proyecto:
#   1. Agente Analista       -> verifica que existan las piezas requeridas
#   2. Agente Desarrollador  -> compila el código fuente
#   3. Agente Probador       -> ejecuta las pruebas automáticas
#   4. Agente Demostrador    -> ejecuta la aplicación de demostración
#   5. Agente Documentador   -> verifica documentación, UML e infografía
#   6. Agente Reportero      -> genera salida/informe-flujo.md
#
# Si cualquier etapa falla, el flujo se detiene con código de error.
# Uso:  bash scripts/flujo_agentico.sh
# =============================================================================
set -euo pipefail

# Se trabaja siempre desde la raíz del proyecto, sin importar desde dónde se invoque.
RAIZ="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$RAIZ"

CARPETA_CLASES="salida/clases"
INFORME="salida/informe-flujo.md"
OPCIONES_JAVA="-Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8"
declare -a RESULTADOS=()

# --- Utilidades ---------------------------------------------------------------

# Usa javac si existe; si no, invoca el compilador incluido en el módulo jdk.compiler.
compilar() {
  if command -v javac >/dev/null 2>&1; then
    javac -encoding UTF-8 "$@"
  else
    java -m jdk.compiler/com.sun.tools.javac.Main -encoding UTF-8 "$@"
  fi
}

# Imprime el encabezado de una etapa.
etapa() { echo; echo "===== $1 ====="; }

# Registra el resultado de una etapa para el informe final.
registrar() { RESULTADOS+=("| $1 | $2 |"); }

# --- 1. Agente Analista -------------------------------------------------------
etapa "1. AGENTE ANALISTA: verificación de la estructura"
for ruta in src/main/java src/test/java docs/uml README.md; do
  [ -e "$ruta" ] || { echo "Falta: $ruta"; exit 1; }
done
TOTAL_FUENTES=$(find src -name "*.java" | wc -l)
echo "Archivos fuente encontrados: $TOTAL_FUENTES"
registrar "Análisis de estructura" "OK ($TOTAL_FUENTES archivos .java)"

# --- 2. Agente Desarrollador --------------------------------------------------
etapa "2. AGENTE DESARROLLADOR: compilación"
rm -rf salida && mkdir -p "$CARPETA_CLASES"
compilar -d "$CARPETA_CLASES" $(find src -name "*.java")
echo "Compilación exitosa."
registrar "Compilación" "OK"

# --- 3. Agente Probador -------------------------------------------------------
etapa "3. AGENTE PROBADOR: pruebas automáticas"
java $OPCIONES_JAVA -cp "$CARPETA_CLASES" edu.plataforma.abstractfactory.PruebasAbstractFactory \
  | tee salida/resultado-pruebas.txt
RESUMEN_PRUEBAS=$(grep "^Resumen" salida/resultado-pruebas.txt)
registrar "Pruebas automáticas" "OK — ${RESUMEN_PRUEBAS#Resumen: }"

# --- 4. Agente Demostrador ----------------------------------------------------
etapa "4. AGENTE DEMOSTRADOR: ejecución de la demo"
java $OPCIONES_JAVA -cp "$CARPETA_CLASES" edu.plataforma.abstractfactory.aplicacion.AplicacionDemo \
  | tee salida/resultado-demo.txt
# La demo debe mostrar ambos casos de uso y el error controlado de la familia mezclada.
grep -q "CASO DE USO 1" salida/resultado-demo.txt && grep -q "CASO DE USO 2" salida/resultado-demo.txt \
  || { echo "La demo no mostró ambos casos de uso"; exit 1; }
grep -q "Error controlado" salida/resultado-demo.txt || { echo "Falta el error controlado"; exit 1; }
registrar "Aplicación de demostración" "OK ($(wc -l < salida/resultado-demo.txt) líneas de salida, 2 casos de uso)"

# --- 5. Agente Documentador ---------------------------------------------------
etapa "5. AGENTE DOCUMENTADOR: verificación de documentación"
for archivo in docs/patron-abstract-factory.md docs/casos-de-uso.md docs/flujo-agentico.md \
               docs/uml/diagramas-uml.md docs/infografia-abstract-factory.svg; do
  [ -s "$archivo" ] || { echo "Falta o está vacío: $archivo"; exit 1; }
  echo "  presente: $archivo"
done
registrar "Documentación, UML e infografía" "OK"

# --- 6. Agente Reportero ------------------------------------------------------
etapa "6. AGENTE REPORTERO: informe final"
{
  echo "# Informe del flujo agéntico"
  echo
  echo "Generado el $(date '+%Y-%m-%d %H:%M:%S')"
  echo
  echo "| Etapa | Resultado |"
  echo "|---|---|"
  printf '%s\n' "${RESULTADOS[@]}"
} > "$INFORME"
cat "$INFORME"
echo; echo "Flujo agéntico completado sin errores."
