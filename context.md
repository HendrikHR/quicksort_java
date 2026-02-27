Actúe como docente y desarrollador senior en Java.

Necesito resolver el siguiente ejercicio académico:

“Desarrollar la implementación del algoritmo QuickSort presentado, en Java. Para la entrega debo consignar el archivo/proyecto Java y un PDF con una gráfica de varios escenarios probados para la solución. Entregar 2 archivos en un repositorio de GitHub: (1) un archivo .java y (2) la gráfica en .pdf, y adicionalmente (3) un archivo .MD con el texto (prompt) que se usó con ChatGPT para generar el código.”

OBJETIVO  
Implementar QuickSort en Java de forma correcta, reproducible y demostrando su comportamiento en distintos escenarios mediante métricas y una gráfica en PDF.

REQUERIMIENTOS FUNCIONALES (OBLIGATORIOS)

1) Implementar QuickSort en Java (versión presentada en el curso, pero con buenas prácticas):  
  - Debe ordenar un arreglo de enteros \`int\[\]\`.  
  - Debe incluir el método \`quickSort(int\[\] a, int low, int high)\`.  
  - Debe incluir la función \`partition(...)\`.  
  - Debe evitar errores comunes: índices fuera de rango, recursión infinita, etc.

2) Instrumentación / Métricas (para graficar):  
  - Debe contabilizar al menos:  
    - \`comparisons\`: cuántas comparaciones se realizan (en partición y en decisiones).  
    - \`swaps\`: cuántos intercambios/movimientos relevantes se realizan.  
    - \`recursiveCalls\` o \`depthMax\` (opcional pero recomendado).  
  - Debe ser reproducible: si usa números aleatorios, usar \`seed\` fijo.

3) Escenarios de prueba (mínimo estos 4):  
  - Arreglo ya ordenado (best/worst depende de pivote)  
  - Arreglo inverso (otro caso extremo)  
  - Arreglo aleatorio  
  - Arreglo con muchos repetidos (ej. valores en rango pequeño)  
  (Opcional recomendado: “casi ordenado”)

4) Tamaños de entrada:  
  - Probar varios valores de \`n\` (por ejemplo: 1k, 2k, 5k, 10k, 20k)  
  - Evitar tamaños que causen StackOverflow si el pivote es malo (o mitigar con mejoras).

5) Comparación por estrategia de pivote (RECOMENDADO para que el análisis sea más sólido):  
  - Implementar al menos 2 estrategias:  
    A) Pivote “último elemento” (simple/clásico)  
    B) Pivote “mediana de tres” o “aleatorio” (para reducir peores casos)  
  - Ejecutar benchmarks con ambas estrategias y comparar en el PDF.  
  - Si solo se implementa una estrategia, justificarla en el README/MD.

6) Salida en CSV desde consola:  
  - El \`main()\` debe ejecutar todos los escenarios y tamaños, y escribir resultados en CSV:  
    scenario,n,pivotStrategy,comparisons,swaps,recursiveCalls,depthMax  
  - El CSV debe ser fácil de copiar en Excel/Google Sheets para graficar.

7) Validación:  
  - Luego de ordenar, validar que el arreglo realmente quedó ordenado (\`isSorted\`).  
  - Si falla, lanzar excepción.

ENTREGABLES (OBLIGATORIOS)  
A) Archivo Java:  
  - Nombre sugerido: \`QuickSortBench.java\` (o \`QuickSort.java\` si el docente lo exige).  
  - Debe incluir:  
    - Implementación QuickSort  
    - Partición  
    - Estrategias de pivote (si aplica)  
    - Generación de escenarios  
    - Métricas  
    - \`main()\` que imprime el CSV

B) PDF con la gráfica:  
  - Generar gráficos usando el CSV (Excel/Sheets o Python local).  
  - Graficar preferentemente:  
    - \`comparisons\` vs \`n\` por escenario  
    - Comparar estrategias de pivote (si hay más de una)  
  - El PDF debe incluir:  
    - Título  
    - Escenario  
    - Ejes rotulados (n y comparaciones)  
    - Leyenda (estrategia A vs B)

C) Archivo .MD con el texto usado con ChatGPT:  
  - Crear un archivo \`PROMPT.md\` (o \`CHATGPT\_PROMPT.md\`) que contenga:  
    - Este mismo prompt completo (tal cual lo que se usó)  
    - Cualquier instrucción adicional que se haya dado para ajustes

IMPORTANTE SOBRE LA ENTREGA EN GITHUB  
El repositorio debe contener EXACTAMENTE:  
1) \`QuickSortBench.java\` (o el nombre acordado, extensión .java)  
2) \`quicksort\_benchmarks.pdf\`  
3) \`PROMPT.md\` (texto exacto usado con ChatGPT)

FORMATO / CALIDAD  
\- Código limpio, bien comentado, nombres claros.  
\- Sin librerías externas (solo Java estándar).  
\- Reproducible (seed fijo).  
\- Medir comparaciones es preferible a tiempo, porque el tiempo depende de la máquina.  
\- Evitar que QuickSort caiga en peores casos sin control (si el pivote es “último”, advertirlo y/o implementar mediana de tres).

SALIDA ESPERADA DE SU PARTE (ASISTENTE)  
1) Entregar el contenido completo del archivo \`.java\` listo para compilar y ejecutar.  
2) Incluir instrucciones exactas para:  
  - Compilar: \`javac ...\`  
  - Ejecutar: \`java ...\`  
  - Copiar CSV y generar la gráfica en PDF (pasos claros)  
3) Proveer el contenido completo de \`PROMPT.md\` (que incluya este texto).

Comience generando el archivo Java completo con QuickSort + benchmark + CSV.