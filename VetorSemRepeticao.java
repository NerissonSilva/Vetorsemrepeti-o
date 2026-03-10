import java.util.Scanner;

public class VetorSemRepeticao {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] vetor = new int[10];
        int count = 0;

        System.out.println("Digite 10 valores únicos para o vetor:");

        while (count < 10) {
            System.out.print("Digite o valor para a posição " + count + ": ");
            int novoValor = scanner.nextInt();
            boolean repetido = false;

            // Percorre o vetor até a posição anterior para verificar se o valor já existe
            for (int i = 0; i < count; i++) {
                if (vetor[i] == novoValor) {
                    repetido = true;
                    break;
                }
            }

            if (repetido) {
                System.out.println("Valor repetido! Por favor, digite um valor diferente dos anteriores.");
            } else {
                vetor[count] = novoValor;
                count++;
            }
        }

        System.out.println("\nOs 10 números digitados são:");
        for (int i = 0; i < 10; i++) {
            System.out.print(vetor[i] + (i == 9 ? "" : " "));
        }
        System.out.println(); // UMA LINHA NOVA

        scanner.close();
    }
}
