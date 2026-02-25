import java.util.*;

public class PruebaMapas {

    public static void main(String[] args) {
        int[] tamaños = {100, 1000, 10000, 100000};

        for (int n : tamaños) {
            System.out.println("\n--- Probando con " + n + " elementos ---");

            probarHashMap(n);
            probarLinkedHashMap(n);
            probarTreeMap(n);
        }
    }

    public static void probarHashMap(int n) {
        Runtime runtime = Runtime.getRuntime();
        runtime.gc();

        long memoriaAntes = runtime.totalMemory() - runtime.freeMemory();
        long inicio = System.nanoTime();

        Map<String, String> mapa = new HashMap<>();

        for (int i = 0; i < n; i++) {
            mapa.put("COD" + i, "Producto" + i);
        }

        long fin = System.nanoTime();
        long memoriaDespues = runtime.totalMemory() - runtime.freeMemory();

        System.out.println("HashMap -> Tiempo: " + (fin - inicio) +
                " ns | Memoria: " + (memoriaDespues - memoriaAntes) + " bytes");
    }

    public static void probarLinkedHashMap(int n) {
        Runtime runtime = Runtime.getRuntime();
        runtime.gc();

        long memoriaAntes = runtime.totalMemory() - runtime.freeMemory();
        long inicio = System.nanoTime();

        Map<String, String> mapa = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {
            mapa.put("COD" + i, "Producto" + i);
        }

        long fin = System.nanoTime();
        long memoriaDespues = runtime.totalMemory() - runtime.freeMemory();

        System.out.println("LinkedHashMap -> Tiempo: " + (fin - inicio) +
                " ns | Memoria: " + (memoriaDespues - memoriaAntes) + " bytes");
    }

    public static void probarTreeMap(int n) {
        Runtime runtime = Runtime.getRuntime();
        runtime.gc();

        long memoriaAntes = runtime.totalMemory() - runtime.freeMemory();
        long inicio = System.nanoTime();

        Map<String, String> mapa = new TreeMap<>();

        for (int i = 0; i < n; i++) {
            mapa.put("COD" + i, "Producto" + i);
        }

        long fin = System.nanoTime();
        long memoriaDespues = runtime.totalMemory() - runtime.freeMemory();

        System.out.println("TreeMap -> Tiempo: " + (fin - inicio) +
                " ns | Memoria: " + (memoriaDespues - memoriaAntes) + " bytes");
    }
}