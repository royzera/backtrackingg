import java.util.*;

public class NQueens {

    private long iterationsFirst = 0;
    private long iterationsAll   = 0;

    // retorna a primeira solucao valida para o problema das n-rainhas
    public int[] solveFirst(int n) {
        iterationsFirst = 0;
        int[] board = new int[n]; // board[row] = coluna onde a rainha foi colocada
        Arrays.fill(board, -1);
        solveFirstBT(board, 0, n);
        return board;
    }

    // tenta posicionar uma rainha em cada coluna da linha atual
    // para assim que encontra uma posicao valida e segue para a proxima linha
    private boolean solveFirstBT(int[] board, int row, int n) {
        if (row == n) return true;

        for (int col = 0; col < n; col++) {
            iterationsFirst++;
            if (isSafe(board, row, col)) {
                board[row] = col;
                if (solveFirstBT(board, row + 1, n)) return true;
                board[row] = -1; // backtrack
            }
        }
        return false;
    }

    // retorna todas as solucoes possiveis
    public List<int[]> solveAll(int n) {
        iterationsAll = 0;
        List<int[]> solutions = new ArrayList<>();
        int[] board = new int[n];
        Arrays.fill(board, -1);
        solveAllBT(board, 0, n, solutions);
        return solutions;
    }

    // diferente do solveFirstBT, nao para ao encontrar uma solucao
    // continua explorando todas as combinacoes possiveis
    private void solveAllBT(int[] board, int row, int n, List<int[]> solutions) {
        if (row == n) {
            solutions.add(board.clone());
            return;
        }
        for (int col = 0; col < n; col++) {
            iterationsAll++;
            if (isSafe(board, row, col)) {
                board[row] = col;
                solveAllBT(board, row + 1, n, solutions);
                board[row] = -1; // backtrack
            }
        }
    }

    // verifica se colocar uma rainha em (row, col) gera conflito
    // com alguma rainha ja posicionada nas linhas anteriores
    private boolean isSafe(int[] board, int row, int col) {
        for (int r = 0; r < row; r++) {
            if (board[r] == col) return false; // mesma coluna
            if (Math.abs(board[r] - col) == Math.abs(r - row)) return false; // diagonal
        }
        return true;
    }

    public long getIterationsFirst() { return iterationsFirst; }
    public long getIterationsAll()   { return iterationsAll; }

    public void printBoard(int[] board) {
        int n = board.length;
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n; c++)
                System.out.print(board[r] == c ? "Q " : ". ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        NQueens nq = new NQueens();

        System.out.println("=".repeat(70));
        System.out.println("                PROBLEMA DAS N-RAINHAS");
        System.out.println("=".repeat(70));
        System.out.printf("%-6s %-14s %-14s %-14s %-14s%n",
                "N", "1a Sol (iter)", "Todas (iter)", "No Solucoes", "Tempo All (ms)");
        System.out.println("-".repeat(70));

        for (int n = 2; n <= 14; n++) {
            nq.solveFirst(n);
            long itFirst = nq.getIterationsFirst();

            long t0 = System.currentTimeMillis();
            List<int[]> all = nq.solveAll(n);
            long dt = System.currentTimeMillis() - t0;
            long itAll = nq.getIterationsAll();

            System.out.printf("%-6d %-14d %-14d %-14d %-14d%n",
                    n, itFirst, itAll, all.size(), dt);
        }

        System.out.println();
        System.out.println("--- Primeira solucao para N=8 ---");
        NQueens nq2 = new NQueens();
        int[] sol = nq2.solveFirst(8);
        nq2.printBoard(sol);
    }
}