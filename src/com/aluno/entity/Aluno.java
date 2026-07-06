package com.aluno.entity;

import java.util.Scanner;

public class Aluno {

    private String nome;
    private String escola;
    private float notas[];
    private float media;

    //Método construtor.
    public  Aluno(String nome, String escola){
        this.nome = nome;
        this.escola = escola;
        notas = new float[3];
    }
    //Método para ler as notas
    public void setLerNotas(Scanner sc) {
        for (int i = 0; i < notas.length; i++) {

            System.out.println("Digite a nota " + (i + 1) + ": ");
            notas[i] = sc.nextFloat();
        }
    }

    //Método para calcular a média
    public void calculaMedia(){
        float soma = 0;

        for (int i = 0; i < notas.length; i++) {

            soma += notas[i];

        }

        media = soma / notas.length;
    }

    /*Métodos de validação de nota, se a nota for menor do que 0 e maior do que 10 o programa estoura uma "exception" não
    permitindo que o valor seja armazenado.
    Esta ação é realizada ao sinalizar, na mesma linha de declaração do método o aviso "throws Exception" e
    através do comando "throw new Exception()" após uma verificação de uma condição, e entre parênteses escrevemos uma
    mensagem sobre a ação que deverá ser corrigida, como no exemplo abaixo.
     */
    public void validaNota1(float nota1) throws Exception {
        for (int i = 0; i < notas.length; i++) {
            if ((this.notas[i] < 0.0 || this.notas[i] > 10)) {
                throw new Exception("A nota digitada é inválida! Por favor digite uma nota entre 0.0 e 10.0");
            } else {
                this.notas[i] = nota1;
            }
        }
    }


    //Método para exibição dos dados do aluno cadastrado.
    public void exibeAluno(){
        System.out.println("Nome do aluno: " + this.nome);
        System.out.println("Escola do aluno: " + this.escola);
        System.out.println("Média do aluno: " + this.media);
    }


}

