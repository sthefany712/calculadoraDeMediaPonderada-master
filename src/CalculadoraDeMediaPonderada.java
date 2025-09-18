import java.util.Scanner;

public class CalculadoraDeMediaPonderada {
    String nome;
    double nota1;
    double nota2;
    double nota3;
    int peso1;
    int peso2;
    int peso3;

    public void solicitarDados(){
        //System.out.print("Iniciando projeto");
        Scanner leitorString = new Scanner(System.in);

        System.out.print("Digite o nome do aluno: ");
        nome = leitorString.nextLine();
        solicitarNotas();
        solicitarPesos();
    }

    public void solicitarNotas(){
        Scanner leitorDouble = new Scanner(System.in);
        System.out.println("Insira a nota obtida pelo aluno: ");
        System.out.print("Nota 1: ");
        nota1 = leitorDouble.nextDouble();
        System.out.print("Nota 2: ");
        nota2 = leitorDouble.nextDouble();
        System.out.print("Nota 3: ");
        nota3 = leitorDouble.nextDouble();
    }

    public void solicitarPesos(){
        Scanner leitorInt = new Scanner(System.in);
        System.out.println("Insira o peso correspondente a cada nota: ");
        System.out.print("Peso 1: ");
        peso1 = leitorInt.nextInt();
        System.out.print("Peso 2: ");
        peso2 = leitorInt.nextInt();
        System.out.print("Peso 3: ");
        peso3 = leitorInt.nextInt();

        realizarCalculo();
    }

    public void realizarCalculo(){
        double multiplicacaoNotaPeso = (nota1 * peso1)+ (nota2 * peso2)+(nota3* peso3);
        int somaDosPesos = peso1 + peso2 + peso3;
        double divisaoNotasPesos = multiplicacaoNotaPeso / somaDosPesos;

       // System.out.println(multiplicacaoNotaPeso);
        //System.out.println(somaDosPesos);
        String valorDivisaoNotasPesos = String.format("%.1f", divisaoNotasPesos);
        System.out.println("A média ponderada do(a) aluno(a) " + nome + " é: " + valorDivisaoNotasPesos);
    }
}
