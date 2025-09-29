package br.senai.sp.jandira.ds1t.academia;

import br.senai.sp.jandira.ds1t.academia.model.AcademiaApp;

public class Academia {
    public static void main(String[] args) {
        System.out.println("Sr Treinador vamos comesar a ver como estão seus alunos?");

        AcademiaApp celso = new AcademiaApp();

        celso.ReceberDadosDoAluno();
    }
}
