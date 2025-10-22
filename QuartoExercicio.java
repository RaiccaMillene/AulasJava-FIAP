 import java.util.Scanner;

public class QuartoExercicio {
    public static void main(String args[]) {

        float peso;
        float altura;

        Scanner entrada = new Scanner(System.in);
        System.out.println("Entre com o seu peso:");
        peso = entrada.nextFloat();

        System.out.println("Entre com a seu altura:");
        altura = entrada.nextFloat();

        float imc = altura / (altura * altura);
        System.out.println("Seu imc é: " + imc);


        if (imc < 18.5) {
            System.out.println("Você está abaixo do peso");
        } else if (imc >= 18.6 && imc <= 24.9) {
            System.out.println("Você está com o peso normal");
        } else if (imc >= 25 && imc <= 29.9){
            System.out.println("Você está acima do peso");
        } else if (imc >= 30 && imc <= 34.9){
            System.out.println("Você está com obesidade grau 1");
        } else if (imc >= 35 && imc <= 39.9){
            System.out.println("Você está com obesidade grau 2 (severa)");
        } else if (imc >= 40){
            System.out.println("Você está com obesidade grau 3 (mórbida).");
        }

    }
}

