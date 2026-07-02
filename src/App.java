import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        // Cria o Scanner para ler as palavras
        Scanner sc = new Scanner(System.in);

        // Lê a primeira palavra
        System.out.print("Digite a primeira palavra: ");
        String s1 = sc.nextLine();

        // Lê a segunda palavra
        System.out.print("Digite a segunda palavra: ");
        String s2 = sc.nextLine();

        // Cria a matriz que armazenará as distâncias
        int[][] dp = new int[s1.length() + 1][s2.length() + 1];

        // Preenche a primeira coluna
        for (int i = 0; i <= s1.length(); i++) {
            dp[i][0] = i;
        }

        // Preenche a primeira linha
        for (int j = 0; j <= s2.length(); j++) {
            dp[0][j] = j;
        }

        // Percorre toda a matriz
        for (int i = 1; i <= s1.length(); i++) {

            for (int j = 1; j <= s2.length(); j++) {

                // Variável que guarda o custo da substituição
                int custo;

                // Se os caracteres forem iguais, não há custo
                if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    custo = 0;
                } else {
                    // Caso contrário, custa 1 substituir
                    custo = 1;
                }

                // Calcula o menor valor entre:
                // Remover
                // Inserir
                // Substituir
                dp[i][j] = Math.min(
                        Math.min(
                                dp[i - 1][j] + 1,
                                dp[i][j - 1] + 1
                        ),
                        dp[i - 1][j - 1] + custo
                );
            }
        }

        // Exibe a matriz (opcional, útil para entender o algoritmo)
        System.out.println("\nMatriz de Levenshtein:");

        for (int i = 0; i <= s1.length(); i++) {

            for (int j = 0; j <= s2.length(); j++) {

                System.out.print(dp[i][j] + "\t");

            }

            System.out.println();

        }

        // Mostra a distância encontrada
        System.out.println("\nDistância de Levenshtein: " + dp[s1.length()][s2.length()]);

        sc.close();
    }
}