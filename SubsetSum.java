import java.util.*;

public class SubsetSum {

    private long iterationsFirst = 0;
    private long iterationsAll   = 0;

    // retorna o primeiro subconjunto nao-vazio cuja soma e zero
    public List<Integer> findFirst(int[] set) {
        iterationsFirst = 0;
        List<Integer> current = new ArrayList<>();
        List<Integer> result  = new ArrayList<>();
        findFirstBT(set, 0, current, result);
        return result;
    }

    // testa cada elemento a partir do indice idx, incluindo ou nao no subconjunto atual
    // para quando encontra soma zero
    private boolean findFirstBT(int[] set, int idx, List<Integer> current, List<Integer> result) {
        iterationsFirst++;

        if (!current.isEmpty() && sum(current) == 0) {
            result.addAll(current);
            return true;
        }

        for (int i = idx; i < set.length; i++) {
            iterationsFirst++;
            current.add(set[i]);
            if (findFirstBT(set, i + 1, current, result)) return true;
            current.remove(current.size() - 1); // backtrack
        }
        return false;
    }

    // retorna todos os subconjuntos nao-vazios cuja soma e zero
    public List<List<Integer>> findAll(int[] set) {
        iterationsAll = 0;
        List<List<Integer>> results = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        findAllBT(set, 0, current, results);
        return results;
    }

    // diferente do findFirstBT, nao para ao encontrar uma solucao
    // continua explorando todo o espaco de subconjuntos
    private void findAllBT(int[] set, int idx, List<Integer> current, List<List<Integer>> results) {
        iterationsAll++;

        if (!current.isEmpty() && sum(current) == 0)
            results.add(new ArrayList<>(current));

        for (int i = idx; i < set.length; i++) {
            iterationsAll++;
            current.add(set[i]);
            findAllBT(set, i + 1, current, results);
            current.remove(current.size() - 1); // backtrack
        }
    }

    private int sum(List<Integer> list) {
        int s = 0;
        for (int v : list) s += v;
        return s;
    }

    public long getIterationsFirst() { return iterationsFirst; }
    public long getIterationsAll()   { return iterationsAll; }

    // gera um conjunto aleatorio de inteiros no intervalo [-range, +range]
    public static int[] generateSet(int size, int range, long seed) {
        Random rnd = new Random(seed);
        int[] arr = new int[size];
        for (int i = 0; i < size; i++)
            arr[i] = rnd.nextInt(2 * range + 1) - range;
        return arr;
    }

    public static void main(String[] args) {
        SubsetSum ss = new SubsetSum();

        int[][] examples = {
            {-7, -3, -2,  5, 8},
            { 1,  2,  3,  4, 5, 10},
            {-5,  2,  3, -1, 1}
        };

        System.out.println("=".repeat(75));
        System.out.println("              SOMA DOS SUBCONJUNTOS - exemplos pequenos");
        System.out.println("=".repeat(75));

        for (int[] ex : examples) {
            System.out.println("\nConjunto: " + Arrays.toString(ex));
            System.out.println("-".repeat(50));

            List<Integer> first = ss.findFirst(ex);
            System.out.printf("  1a solucao : %-30s  iter=%d%n",
                    first.isEmpty() ? "Nenhuma" : first.toString(),
                    ss.getIterationsFirst());

            List<List<Integer>> all = ss.findAll(ex);
            System.out.printf("  Todas      : %d subconjunto(s)%30s  iter=%d%n",
                    all.size(), "", ss.getIterationsAll());
            for (List<Integer> sub : all)
                System.out.println("              " + sub);
        }

        // conjuntos com positivos e negativos
        System.out.println();
        System.out.println("=".repeat(75));
        System.out.println("           CONJUNTOS GRANDES - performance (1a solucao)");
        System.out.println("=".repeat(75));
        System.out.printf("%-8s %-12s %-16s %-12s %-12s%n",
                "Tam.", "Range", "1a Sol?", "Iteracoes", "Tempo(ms)");
        System.out.println("-".repeat(75));

        int[] sizes = {10, 15, 20, 25, 30, 35, 40, 50};
        for (int size : sizes) {
            int[] big = generateSet(size, 50, 42L);
            long t0 = System.currentTimeMillis();
            List<Integer> res = ss.findFirst(big);
            long dt = System.currentTimeMillis() - t0;
            System.out.printf("%-8d %-12s %-16s %-12d %-12d%n",
                    size, "[-50,50]",
                    res.isEmpty() ? "Nao" : "Sim(tam=" + res.size() + ")",
                    ss.getIterationsFirst(), dt);
        }

        // conjuntos so positivos: pior caso pois nunca existe solucao
        System.out.println();
        System.out.println("=".repeat(75));
        System.out.println("    CONJUNTOS SO POSITIVOS - pior caso (sem solucao possivel)");
        System.out.println("=".repeat(75));
        System.out.printf("%-8s %-12s %-16s %-12s %-12s%n",
                "Tam.", "Range", "1a Sol?", "Iteracoes", "Tempo(ms)");
        System.out.println("-".repeat(75));

        int[] worstSizes = {10, 15, 20, 22, 24, 26, 28, 30};
        for (int size : worstSizes) {
            int[] pos = generateSet(size, 50, 99L);
            for (int i = 0; i < pos.length; i++) pos[i] = Math.abs(pos[i]) + 1;
            long t0 = System.currentTimeMillis();
            List<Integer> res = ss.findFirst(pos);
            long dt = System.currentTimeMillis() - t0;
            System.out.printf("%-8d %-12s %-16s %-12d %-12d%n",
                    size, "[1,51]",
                    res.isEmpty() ? "Nao" : "Sim",
                    ss.getIterationsFirst(), dt);
        }
    }
}