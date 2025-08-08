public class Main {
    public static void main(String[] args) {
        /*
        MÓDULO 5 – Calculadora de Notas
        Objetivo: Calcular a média de 3 notas.
        Variáveis sugeridas: double nota1, nota2, nota3.
        Tarefas:
        Guardar 3 notas.
        Calcular a média: (nota1 + nota2 + nota3) / 3.
        Imprimir:
        Média do aluno: 7.5
        Extra: Mostrar “Aprovado” se média ≥ 6, senão “Reprovado”.
         */

        Double nota1 = 8.5;
        Double nota2 = 7.0;
        Double nota3 = 9.7;
        Double media = (nota1 + nota2 + nota3) / 3;

        System.out.println("\nCalculadora de Notas");
        System.out.println("Nota1: " + nota1);
        System.out.println("Nota2: " + nota2);
        System.out.println("Nota3: " + nota3);
        System.out.println("\nMédia do Aluno: " + media);

        if (media >= 6) {
            System.out.println("\nAprovado!");
        } else {
            System.out.println("\nReprovado!");
        }






    }
}
