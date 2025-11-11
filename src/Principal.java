import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JOptionPane;

public class Principal {

    // Lista original (não deve ser alterada pelos algoritmos)
    static ArrayList<Integer> listaOriginal = new ArrayList<>();

    // Resultados dos algoritmos
    static ArrayList<Integer> listaOrdenadaAlg1 = new ArrayList<>(); // Counting Sort
    static ArrayList<Integer> listaOrdenadaAlg2 = new ArrayList<>(); // Collections.sort (comparação)

    // Tempos de execução em nanossegundos
    static long tempoAlg1Ns = 0; // Counting Sort
    static long tempoAlg2Ns = 0; // Collections.sort

    public static void main(String[] args) {

        String opcao = "";

        while (!opcao.equals("7")) {
            opcao = JOptionPane.showInputDialog(
                    " 1 - Preencher Lista (lista do trabalho) \n" +
                            " 2 - Ordenar a Lista (Alg 1 - Counting Sort) \n" +
                            " 3 - Ordenar a Lista (Alg 2 - Collections.sort) \n" +
                            " 4 - Apresentar as listas ordenadas \n" +
                            " 5 - Apresentar a lista original \n" +
                            " 6 - Apresentar os tempos de execução \n" +
                            " 7 - Sair \n" +
                            " 8 - Preencher Lista Grande");

            if (opcao == null) {
                // Usuário cancelou -> sai do programa
                break;
            }

            switch (opcao) {
                case "1":
                    preencherListaTrabalho();
                    break;
                case "2":
                    ordenarListaCountingSort();
                    break;
                case "3":
                    ordenarListaCollectionsSort();
                    break;
                case "4":
                    apresentarListasOrdenadas();
                    break;
                case "5":
                    apresentarListaOriginal();
                    break;
                case "6":
                    apresentarTempos();
                    break;
                case "7":
                    // sair
                    break;
                case "8":
                    preencherListaGrande();
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }
        }
    }

    // 1) Preencher a lista com os números do enunciado
    public static void preencherListaTrabalho() {
        listaOriginal.clear();

        int[] dados = {
                432, 999999, 809, 213, 725, 37, 960, 578, 63, 921, 145,
                689, 281, 506, 955, 194, 374, 820, 62, 890, 485,
                786, 911, 394, 178, 627, 902, 420, 579, 733, 96,
                311, 654, 250, 771, 9, 624, 712, 135, 505, 884,
                445, 688, 77, 912, 721, 390, 538, 893, 470, 679,
                1, 869, 302, 946, 561, 144, 790, 422, 769, 57,
                899, 308, 687, 469, 237, 630, 961, 36, 578, 799,
                180, 628, 886, 298, 835, 62, 974, 214, 518, 746,
                132, 899, 243, 511, 798, 235, 681, 61, 918, 375,
                692, 993, 183, 553, 846, 24, 954, 286, 647, 129
        };

        for (int v : dados) {
            listaOriginal.add(v);
        }

        JOptionPane.showMessageDialog(null, "Lista preenchida com " + listaOriginal.size() + " elementos.");
    }

    // 2) Alg 1: Counting Sort
    public static void ordenarListaCountingSort() {
        if (listaOriginal.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Preencha a lista primeiro (opção 1).");
            return;
        }

        // Copia para um array de int (Counting Sort trabalha melhor em array)
        int n = listaOriginal.size();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = listaOriginal.get(i);
        }

        long inicio = System.nanoTime();
        countingSort(arr);
        long fim = System.nanoTime();
        tempoAlg1Ns = fim - inicio;

        // Converte de volta para listaOrdenadaAlg1
        listaOrdenadaAlg1.clear();
        for (int v : arr) {
            listaOrdenadaAlg1.add(v);
        }

        JOptionPane.showMessageDialog(null, "Lista ordenada com Counting Sort (Alg 1).");
    }

    // Implementação do Counting Sort assumindo apenas inteiros >= 0
    public static void countingSort(int[] arr) {
        if (arr.length == 0)
            return;

        // Encontra valor máximo
        int max = arr[0];
        for (int v : arr) {
            if (v > max) {
                max = v;
            }
        }

        // Array de contagem [0..max]
        int[] count = new int[max + 1];

        // Contagem de ocorrências
        for (int v : arr) {
            count[v]++;
        }

        // Soma acumulada (para posição estável)
        for (int i = 1; i <= max; i++) {
            count[i] += count[i - 1];
        }

        // Array de saída
        int[] output = new int[arr.length];

        // Preenche a saída de forma estável (varrendo do final para o início)
        for (int i = arr.length - 1; i >= 0; i--) {
            int v = arr[i];
            int pos = count[v] - 1;
            output[pos] = v;
            count[v]--;
        }

        // Copia de volta para o array original
        for (int i = 0; i < arr.length; i++) {
            arr[i] = output[i];
        }
    }

    // 3) Alg 2: usar Collections.sort como comparação (você pode depois trocar por
    // Bubble, Quick etc.)
    public static void ordenarListaCollectionsSort() {
        if (listaOriginal.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Preencha a lista primeiro (opção 1).");
            return;
        }

        listaOrdenadaAlg2.clear();
        listaOrdenadaAlg2.addAll(listaOriginal);

        long inicio = System.nanoTime();
        Collections.sort(listaOrdenadaAlg2);
        long fim = System.nanoTime();
        tempoAlg2Ns = fim - inicio;

        JOptionPane.showMessageDialog(null, "Lista ordenada com Collections.sort (Alg 2).");
    }

    // 4) Mostrar listas ordenadas
    public static void apresentarListasOrdenadas() {
        StringBuilder sb = new StringBuilder();

        sb.append("Lista ordenada (Alg 1 - Counting Sort):\n");
        if (listaOrdenadaAlg1.isEmpty()) {
            sb.append("  Ainda não foi executado.\n");
        } else {
            sb.append(listaOrdenadaAlg1).append("\n");
        }

        sb.append("\nLista ordenada (Alg 2 - Collections.sort):\n");
        if (listaOrdenadaAlg2.isEmpty()) {
            sb.append("  Ainda não foi executado.\n");
        } else {
            sb.append(listaOrdenadaAlg2).append("\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // 5) Mostrar lista original
    public static void apresentarListaOriginal() {
        if (listaOriginal.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Lista original ainda não foi preenchida.");
        } else {
            JOptionPane.showMessageDialog(null, "Lista original:\n" + listaOriginal);
        }
    }

    // 6) Mostrar tempos de execução
    public static void apresentarTempos() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tempos de execução:\n\n");

        if (tempoAlg1Ns == 0) {
            sb.append("Alg 1 (Counting Sort): ainda não executado.\n");
        } else {
            double ms1 = tempoAlg1Ns / 1_000_000.0;
            sb.append(String.format("Alg 1 (Counting Sort): %.3f ms (%d ns)\n", ms1, tempoAlg1Ns));
        }

        if (tempoAlg2Ns == 0) {
            sb.append("Alg 2 (Collections.sort): ainda não executado.\n");
        } else {
            double ms2 = tempoAlg2Ns / 1_000_000.0;
            sb.append(String.format("Alg 2 (Collections.sort): %.3f ms (%d ns)\n", ms2, tempoAlg2Ns));
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // 8) Preenche uma lista com muitos números aleatórios
    public static void preencherListaGrande() {
        listaOriginal.clear();

        int tamanho = Integer.parseInt(
                JOptionPane.showInputDialog("Quantos elementos deseja gerar? Ex: 100000"));

        for (int i = 0; i < tamanho; i++) {
            listaOriginal.add((int) (Math.random() * 100000)); // até 100 mil
        }

        JOptionPane.showMessageDialog(null,
                "Lista grande gerada com " + listaOriginal.size() + " elementos.");
    }

}
