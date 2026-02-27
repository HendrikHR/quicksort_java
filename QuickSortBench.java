/**
 * QuickSortBench.java
 *
 * Implementación de QuickSort en Java con "benchmark" reproducible y salida CSV.
 * Incluye 2 estrategias de pivote:
 *  - LAST: último elemento como pivote (clásico, puede degradar en ordenado/inverso)
 *  - MEDIAN3: mediana de tres (low, mid, high) para reducir peores casos típicos
 *
 * Métricas:
 *  - comparisons: número de comparaciones relevantes usadas en partición y selección
 *  - swaps: número de intercambios en el arreglo
 *  - recursiveCalls: número de llamadas recursivas realizadas
 *  - maxDepth: profundidad máxima alcanzada
 *
 * Escenarios:
 *  - Ordenado
 *  - Inverso
 *  - Aleatorio
 *  - Repetidos (muchos valores duplicados)
 *  - CasiOrdenado
 *
 * Compilar:
 *   javac QuickSortBench.java
 *
 * Ejecutar:
 *   java QuickSortBench
 *
 * El programa imprime CSV:
 * scenario,n,pivotStrategy,comparisons,swaps,recursiveCalls,maxDepth
 */
import java.util.Arrays;
import java.util.Random;

public class QuickSortBench {

    public enum PivotStrategy {
        LAST,
        MEDIAN3
    }

    public static final class Stats {
        public long comparisons = 0;
        public long swaps = 0;
        public long recursiveCalls = 0;
        public int maxDepth = 0;

        public void updateDepth(int depth) {
            if (depth > maxDepth) maxDepth = depth;
        }
    }

    // -----------------------------
    // QuickSort público
    // -----------------------------
    public static Stats quickSort(int[] a, PivotStrategy strategy) {
        Stats st = new Stats();
        quickSort(a, 0, a.length - 1, strategy, st, 1);
        return st;
    }

    private static void quickSort(int[] a, int low, int high, PivotStrategy strategy, Stats st, int depth) {
        st.recursiveCalls++;
        st.updateDepth(depth);

        if (low >= high) return;

        int p = partition(a, low, high, strategy, st);
        quickSort(a, low, p - 1, strategy, st, depth + 1);
        quickSort(a, p + 1, high, strategy, st, depth + 1);
    }

    // -----------------------------
    // Partition (Lomuto)
    // -----------------------------
    private static int partition(int[] a, int low, int high, PivotStrategy strategy, Stats st) {
        // Elegir pivote moviéndolo a high
        if (strategy == PivotStrategy.MEDIAN3) {
            int pivotIndex = medianOfThreeIndex(a, low, high, st);
            swap(a, pivotIndex, high, st);
        }
        // strategy LAST: pivote ya está en high

        int pivot = a[high];
        int i = low;

        for (int j = low; j < high; j++) {
            st.comparisons++; // compara a[j] <= pivot
            if (a[j] <= pivot) {
                swap(a, i, j, st);
                i++;
            }
        }
        swap(a, i, high, st);
        return i;
    }

    // Mediana de tres: devuelve índice de la mediana entre (low, mid, high)
    private static int medianOfThreeIndex(int[] a, int low, int high, Stats st) {
        int mid = low + (high - low) / 2;

        int x = a[low];
        int y = a[mid];
        int z = a[high];

        // Comparaciones para determinar mediana (contabilizadas)
        st.comparisons++;
        if (x < y) {
            st.comparisons++;
            if (y < z) {
                return mid; // x < y < z
            } else {
                st.comparisons++;
                if (x < z) return high; // x < z <= y
                return low;            // z <= x < y
            }
        } else {
            st.comparisons++;
            if (x < z) {
                return low; // y <= x < z
            } else {
                st.comparisons++;
                if (y < z) return high; // y < z <= x
                return mid;             // z <= y <= x
            }
        }
    }

    private static void swap(int[] a, int i, int j, Stats st) {
        if (i == j) return;
        int tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
        st.swaps++;
    }

    // -----------------------------
    // Escenarios
    // -----------------------------
    private static int[] scenarioSorted(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i;
        return a;
    }

    private static int[] scenarioReverse(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = n - i;
        return a;
    }

    private static int[] scenarioRandom(int n, long seed) {
        Random rnd = new Random(seed);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt(n * 10 + 1);
        return a;
    }

    // Muchos repetidos: rango pequeño (0..9)
    private static int[] scenarioManyDuplicates(int n, long seed) {
        Random rnd = new Random(seed);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = rnd.nextInt(10);
        return a;
    }

    // Casi ordenado: ~2% swaps aleatorios sobre un arreglo ordenado
    private static int[] scenarioNearlySorted(int n, long seed) {
        Random rnd = new Random(seed);
        int[] a = scenarioSorted(n);
        int k = Math.max(1, n / 50); // ~2%
        for (int t = 0; t < k; t++) {
            int i = rnd.nextInt(n);
            int j = rnd.nextInt(n);
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
        return a;
    }

    private static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) return false;
        }
        return true;
    }

    private static int[] copy(int[] a) {
        return Arrays.copyOf(a, a.length);
    }

    // -----------------------------
    // Main (benchmark + CSV)
    // -----------------------------
    public static void main(String[] args) {
        String[] scenarios = {"Ordenado", "Inverso", "Aleatorio", "Repetidos", "CasiOrdenado"};
        int[] sizes = {1000, 2000, 5000, 10000, 20000};
        long seed = 42L;

        System.out.println("scenario,n,pivotStrategy,comparisons,swaps,recursiveCalls,maxDepth");

        for (String sc : scenarios) {
            for (int n : sizes) {
                int[] base;
                switch (sc) {
                    case "Ordenado":
                        base = scenarioSorted(n);
                        break;
                    case "Inverso":
                        base = scenarioReverse(n);
                        break;
                    case "Aleatorio":
                        base = scenarioRandom(n, seed);
                        break;
                    case "Repetidos":
                        base = scenarioManyDuplicates(n, seed);
                        break;
                    case "CasiOrdenado":
                        base = scenarioNearlySorted(n, seed);
                        break;
                    default:
                        throw new IllegalStateException("Escenario no soportado: " + sc);
                }

                for (PivotStrategy ps : PivotStrategy.values()) {
                    int[] a = copy(base);
                    Stats st = quickSort(a, ps);
                    if (!isSorted(a)) {
                        throw new RuntimeException("QuickSort falló. Escenario=" + sc + " n=" + n + " pivote=" + ps);
                    }
                    System.out.printf("%s,%d,%s,%d,%d,%d,%d%n",
                            sc, n, ps.name(), st.comparisons, st.swaps, st.recursiveCalls, st.maxDepth);
                }
            }
        }
    }
}