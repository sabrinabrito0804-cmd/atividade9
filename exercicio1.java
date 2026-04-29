// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341

import java.util.Scanner; 
public class exercicio1 {

    public static void imprimirArray(int[] numeros) {
        System.out.println("Saída dos dados");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);
        }
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] meuArray = new int[5]; 

        System.out.println("Digite 5 números inteiros:");

        for (int i = 0; i < meuArray.length; i++) {
            System.out.print("Valor " + (i + 1) + ": ");
            meuArray[i] = leitor.nextInt(); 
        }

        imprimirArray(meuArray);

        leitor.close(); 
    }
}

