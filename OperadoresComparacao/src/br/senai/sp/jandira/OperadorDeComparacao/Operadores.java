package br.senai.sp.jandira.OperadorDeComparacao;

public class Operadores {
    public static void main(String[] args) {
        int idade = 18;
        boolean isAprovado = true;
        boolean isMaiorDeIdade = idade > 18;

        boolean teste1 = 10==10;
        System.out.print(" É isso ai?" + teste1);

        boolean teste2 = 10 < 10;
        System.out.println("É isso ai?" + teste2);


        if (idade >= 18 ) {
            System.out.println("Você é menor de idade !");
            System.out.println("Sua Idade é" + idade+ "anos.");

        }else {
            System.out.println("Você é menor de idade !");
            System.out.println("Sua Idade é" + idade+ "anos.");
        }
    }
}
