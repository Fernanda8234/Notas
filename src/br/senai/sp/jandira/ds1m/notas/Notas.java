package br.senai.sp.jandira.ds1m.notas;
import java.util.Scanner;
public class Notas {

    String aluno;
    double[] notas = new double[4];
    double resultado;

    public void obterDadosAlunos() {
        System.out.println("----Cálculo da Média Escolar----");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o nome do(a) aluno(a): ");
        aluno = scanner.nextLine();
    }

    public void solicitarNotas() {
        obterDadosAlunos();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a nota 1: ");
        notas[0] = scanner.nextDouble();

        System.out.print("Digite a nota 2: ");
        notas[1] = scanner.nextDouble();

        System.out.print("Digite a nota 3: ");
        notas[2] = scanner.nextDouble();

        System.out.print("Digite a nota 4: ");
        notas[3] = scanner.nextDouble();

    }

    public void calcularNotas() {
        solicitarNotas();
        double somaNotas = (notas[0]) + (notas[1]) + (notas[2]) + (notas[3]);
        resultado = somaNotas / 4;

    }

    public void exibirResultados() {
        calcularNotas();
        System.out.println("------------Resultado------------");
        System.out.println("Aluno(a): " + aluno);
        System.out.println("Média: " + resultado);

        if (resultado >= 5) {
            System.out.println("Parabéns " + aluno + ", você foi aprovado(a).");

        } else if (resultado < 4) {
            System.out.println("Infelizmente " + aluno + ", você não foi aprovado(a).");

        } else {
            System.out.println("Infelizmente o(a) " + aluno + " está de recuperação.");
        }

        System.out.println("---------------------------------");

    }
}