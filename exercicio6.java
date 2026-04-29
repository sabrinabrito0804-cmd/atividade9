// Nome: Sabrina Custódio Brito
// Matrícula: 1252211621341

import java.util.Scanner;

public class exercicio6 {

    public static void exibirNotas(double[] notas) {
        System.out.println("\nNotas da Turma");
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Aluno %d: %.1f\n", (i + 1), notas[i]);
        }
    }
    public static double calcularMedia(double[] notas) {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }
    public static double encontrarMaior(double[] notas) {
        double maior = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > maior) {
                maior = notas[i];
            }
        }
        return maior;
    }
    public static int contarAprovados(double[] notas) {
        int aprovados = 0;
        for (double nota : notas) {
            if (nota >= 60.0) {
                aprovados++;
            }
        }
        return aprovados;
    }

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double[] notasDaTurma = new double[5];        
        for (int i = 0; i < notasDaTurma.length; i++) {
            System.out.print("Digite a nota do aluno " + (i + 1) + ": ");
            notasDaTurma[i] = leitor.nextDouble();
        }
        exibirNotas(notasDaTurma);
        System.out.printf("Média da turma: %.2f\n", calcularMedia(notasDaTurma));
        System.out.printf("Maior nota: %.1f\n", encontrarMaior(notasDaTurma));
        System.out.println("Alunos aprovados: " + contarAprovados(notasDaTurma));
        leitor.close();
    }
}
