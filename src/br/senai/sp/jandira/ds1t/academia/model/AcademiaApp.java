package br.senai.sp.jandira.ds1t.academia.model;
import java.util.Scanner;

public class AcademiaApp {
    String nomeDoAluno;
    double peso;
    double altura;
    double imc;
    String status;

    public void ReceberDadosDoAluno (){
        Scanner leitor = new Scanner(System.in);

        System.out.print("Treinador para começar qual o nome do aluno?");
        nomeDoAluno = leitor.nextLine();

        System.out.print("Agora me fala o peso do(a) " + nomeDoAluno + ":");
        peso = leitor.nextDouble();

        System.out.print("Agora para terminar, qual a altura do(a) " + nomeDoAluno + "?");
        altura = leitor.nextDouble();

        CalcularImcDoAluno();
    }

    public void CalcularImcDoAluno(){
        double alturaAoQuadrado = altura * altura;
        imc = peso / alturaAoQuadrado;

        ClasificarImc();
    }

    public void ClasificarImc(){
        if (imc <= 18.6){
           status = "O aluno " + nomeDoAluno + "está abaixo do peso";
        }
        else if (imc >= 18.6 && imc < 25.0){
            status  = "O aluno " + nomeDoAluno + " está no peso ideal";
        }
        else if (imc >= 25.0 && imc < 30.0){
            status = "O aluno " + nomeDoAluno + " está levemente acima do peso";
        }
        else if (imc >= 25.0 && imc < 35.0){
            status = "O aluno " + nomeDoAluno + " está com Obesidade grau 1";
        }
        else if (imc >= 35.0 && imc < 40.0) {
            status = "O aluno " + nomeDoAluno + " está com Obesidade grau 2 (severa)";
        }
        else {
            status = "O aluno " + nomeDoAluno + " está com Obesidade grau 3 (mórbida)";
        }
        DemonstrarResultado();
    }

    public void DemonstrarResultado(){

        System.out.println("----------------------------------");
        System.out.println("Vamos ver o resultado");
        System.out.println("----------------------------------");
        System.out.println("O aluno(a) " + nomeDoAluno);
        System.out.println("O imc calculado é: " + imc);
        System.out.println(status);

    }
}
