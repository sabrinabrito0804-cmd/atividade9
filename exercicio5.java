// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341

import java.util.Scanner;

public class exercicio5 {

    public static double calcularMedia(int[] numeros) {
        int soma = 0;
        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }
        return (double) soma / numeros.length;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] meuArray = new int[4];

        System.out.println("Digite 4 números:");
        for (int i = 0; i < meuArray.length; i++) {
            meuArray[i] = leitor.nextInt();
        }

        double media = calcularMedia(meuArray);

        System.out.printf("Média: %.2f\n", media);
        
        leitor.close();
    }
}
