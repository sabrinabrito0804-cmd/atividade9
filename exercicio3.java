// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341

import java.util.Scanner;

public class exercicio3 {

    public static int encontrarMaior(int[] numeros) {
        int maior = numeros[0]; 
        
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > maior) {
                maior = numeros[i]; 
            }
        }
        
        return maior; 
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        int[] meuArray = new int[5];

        System.out.println("Digite 5 números inteiros:");

        for (int i = 0; i < meuArray.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            meuArray[i] = leitor.nextInt();
        }

        int maiorValor = encontrarMaior(meuArray);

        System.out.println("Resultado do maior valor: " + maiorValor);

        leitor.close();
    }
}
