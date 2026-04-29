// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341

import java.util.Scanner;

public class exercicio2 {

    public static int somarArray(int[] numeros) {
        int acumulador = 0; 
        for (int i = 0; i < numeros.length; i++) {
            acumulador += numeros[i]; 
        }
        return acumulador; 
    }
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] meuArray = new int[5];
        System.out.println("Digite 5 números para somar:");
        for (int i = 0; i < meuArray.length; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            meuArray[i] = leitor.nextInt();
        }
        int resultadoSoma = somarArray(meuArray);
        System.out.println("Resultado da soma: " + resultadoSoma);
        leitor.close();
    }
}