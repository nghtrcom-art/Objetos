import com.aluno.entity.Aluno;

import java.util.Scanner;
public class Notas {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Aluno[] alunosV = new Aluno[3];

        for (int i = 0; i < alunosV.length; i++) {

            System.out.println("Digite o nome do aluno: ");
            String nome = sc.nextLine();

            System.out.println("Digite a escola do aluno: ");
            String escola = sc.nextLine();

            Aluno aluno = new Aluno(nome, escola);
            alunosV[i] = aluno;
            aluno.setLerNotas(sc);
            aluno.calculaMedia();
            sc.nextLine();
        }
        for (int i = 0; i < alunosV.length; i++) {
            System.out.println("============================");
            alunosV[i].exibeAluno();
        }
    }
}