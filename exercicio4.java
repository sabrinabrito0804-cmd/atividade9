// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341

import java.util.Scanner;

public class exercicio4 {

    public static int contarPares(int[] numeros) {
        int contador = 0; 
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                contador++; 
            }
        }
        return contador;
         
    }
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        int[] meuArray = new int[6];

        System.out.println("Digite 6 números inteiros:");

        for (int i = 0; i < meuArray.length; i++) {
            System.out.print("Posição " + i + ": ");
            meuArray[i] = leitor.nextInt();
        }
        int totalPares = contarPares(meuArray);
        System.out.println("Resultado Quantidade de pares: " + totalPares);

        leitor.close();
    }
}
