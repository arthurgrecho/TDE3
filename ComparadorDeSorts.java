public class ComparadorDeSorts {

    static class Resultado {
        String nome;
        int trocas;
        int iteracoes;

        Resultado(String nome, int trocas, int iteracoes) {
            this.nome = nome;
            this.trocas = trocas;
            this.iteracoes = iteracoes;
        }
    }

    // ------------------ ALGORITMOS ----------------------

    static Resultado combSort(int[] v) {
        int trocas = 0, iter = 0;
        int n = v.length;
        int gap = n;
        boolean trocado = true;
        double shrink = 1.3;

        while (gap > 1 || trocado) {
            gap = (int) (gap / shrink);
            if (gap < 1) gap = 1;
            trocado = false;

            for (int i = 0; i + gap < n; i++) {
                iter++;
                if (v[i] > v[i + gap]) {
                    int temp = v[i];
                    v[i] = v[i + gap];
                    v[i + gap] = temp;
                    trocas++;
                    trocado = true;
                }
            }
        }
        return new Resultado("Comb Sort", trocas, iter);
    }

    static Resultado gnomeSort(int[] v) {
        int trocas = 0, iter = 0;
        int i = 0;
        int n = v.length;
        while (i < n) {
            iter++;
            if (i == 0 || v[i] >= v[i - 1]) {
                i++;
            } else {
                int temp = v[i];
                v[i] = v[i - 1];
                v[i - 1] = temp;
                trocas++;
                i--;
            }
        }
        return new Resultado("Gnome Sort", trocas, iter);
    }

    static Resultado bucketSort(int[] v) {
        int trocas = 0, iter = 0;
        int n = v.length;
        int max = v[0], min = v[0];
        for (int i = 1; i < n; i++) {
            if (v[i] > max) max = v[i];
            if (v[i] < min) min = v[i];
        }

        int bucketCount = (max - min) / n + 1;
        int[][] buckets = new int[bucketCount][n];
        int[] count = new int[bucketCount];

        for (int i = 0; i < n; i++) {
            iter++;
            int idx = (v[i] - min) / n;
            buckets[idx][count[idx]++] = v[i];
        }

        int k = 0;
        for (int i = 0; i < bucketCount; i++) {
            // Insertion sort interno
            for (int j = 1; j < count[i]; j++) {
                int key = buckets[i][j];
                int m = j - 1;
                while (m >= 0 && buckets[i][m] > key) {
                    iter++;
                    buckets[i][m + 1] = buckets[i][m];
                    trocas++;
                    m--;
                }
                buckets[i][m + 1] = key;
            }
            for (int j = 0; j < count[i]; j++) {
                v[k++] = buckets[i][j];
            }
        }
        return new Resultado("Bucket Sort", trocas, iter);
    }

    static Resultado bubbleSortFlag(int[] v) {
        int trocas = 0, iter = 0;
        boolean trocado = true;
        int n = v.length;
        while (trocado) {
            trocado = false;
            for (int i = 0; i < n - 1; i++) {
                iter++;
                if (v[i] > v[i + 1]) {
                    int temp = v[i];
                    v[i] = v[i + 1];
                    v[i + 1] = temp;
                    trocas++;
                    trocado = true;
                }
            }
            n--;
        }
        return new Resultado("Bubble Sort (Flag)", trocas, iter);
    }

    static Resultado selectionSort(int[] v) {
        int trocas = 0, iter = 0;
        int n = v.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                iter++;
                if (v[j] < v[min]) {
                    min = j;
                }
            }
            if (min != i) {
                int temp = v[i];
                v[i] = v[min];
                v[min] = temp;
                trocas++;
            }
        }
        return new Resultado("Selection Sort", trocas, iter);
    }

    static Resultado cocktailSort(int[] v) {
        int trocas = 0, iter = 0;
        boolean trocado = true;
        int inicio = 0;
        int fim = v.length - 1;

        while (trocado) {
            trocado = false;
            for (int i = inicio; i < fim; i++) {
                iter++;
                if (v[i] > v[i + 1]) {
                    int temp = v[i];
                    v[i] = v[i + 1];
                    v[i + 1] = temp;
                    trocas++;
                    trocado = true;
                }
            }
            if (!trocado) break;
            trocado = false;
            fim--;
            for (int i = fim - 1; i >= inicio; i--) {
                iter++;
                if (v[i] > v[i + 1]) {
                    int temp = v[i];
                    v[i] = v[i + 1];
                    v[i + 1] = temp;
                    trocas++;
                    trocado = true;
                }
            }
            inicio++;
        }
        return new Resultado("Cocktail Sort", trocas, iter);
    }

    // ------------------ EXECUÇÃO E COMPARAÇÃO ----------------------

    static int[] copiarVetor(int[] v) {
        int[] novo = new int[v.length];
        for (int i = 0; i < v.length; i++) novo[i] = v[i];
        return novo;
    }

    static void testar(String nomeVetor, int[] vetor) {
        System.out.println("\n=== Resultados para " + nomeVetor + " ===");

        Resultado[] resultados = new Resultado[6];
        resultados[0] = combSort(copiarVetor(vetor));
        resultados[1] = gnomeSort(copiarVetor(vetor));
        resultados[2] = bucketSort(copiarVetor(vetor));
        resultados[3] = bubbleSortFlag(copiarVetor(vetor));
        resultados[4] = selectionSort(copiarVetor(vetor));
        resultados[5] = cocktailSort(copiarVetor(vetor));

        System.out.printf("%-20s | %-10s | %-10s%n", "Algoritmo", "Trocas", "Iterações");
        System.out.println("-----------------------------------------------");
        for (Resultado r : resultados) {
            System.out.printf("%-20s | %-10d | %-10d%n", r.nome, r.trocas, r.iteracoes);
        }

        // Ranking simples (menos trocas)
        Resultado melhorTroca = resultados[0];
        Resultado melhorIter = resultados[0];
        for (Resultado r : resultados) {
            if (r.trocas < melhorTroca.trocas) melhorTroca = r;
            if (r.iteracoes < melhorIter.iteracoes) melhorIter = r;
        }
        System.out.println("\nMelhor em trocas: " + melhorTroca.nome);
        System.out.println("Melhor em iterações: " + melhorIter.nome);
    }

    public static void main(String[] args) {
        int[] vetor1 = {12, 18, 9, 25, 17, 31, 22, 27, 16, 13, 19, 23, 20, 30, 14, 11, 15, 24, 26, 28};
        int[] vetor2 = {5, 7, 9, 10, 12, 14, 15, 17, 19, 21, 22, 23, 24, 25, 27, 28, 29, 30, 31, 32};
        int[] vetor3 = {99, 85, 73, 60, 50, 40, 35, 30, 25, 20, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6};

        testar("Vetor 1 (aleatório)", vetor1);
        testar("Vetor 2 (ordenado)", vetor2);
        testar("Vetor 3 (invertido)", vetor3);
    }
}
