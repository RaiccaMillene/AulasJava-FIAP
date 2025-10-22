import java.util.Scanner;

public class SextoExercicio {
    public static void main(String args[]) {

        int numero1;
        int numero2;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe seu primeiro número:");
        numero1 = entrada.nextInt();

        System.out.println("Informe seu segundo número:");
        numero2 = entrada.nextInt();

        int soma = numero1 + numero2;
        int subtracao = numero1 - numero2;
        int multiplicacao = numero1 * numero2;
        int divisao = numero1/numero2;


        System.out.println("O resultado é: " + soma);
        System.out.println("O resultado é: " + subtracao);
        System.out.println("O resultado é: " + multiplicacao);
        System.out.println("O resultado é: " + divisao);

    }
}




