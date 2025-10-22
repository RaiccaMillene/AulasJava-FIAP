import java.util.Scanner;

public class QuintoExercicio {
    public static void main(String args[]){

        float nota1;
        float nota2;
        float nota3;
        float nota4;

        Scanner entrada = new Scanner(System.in);
        System.out.println("Informe sua primeira nota :");
        nota1 = entrada.nextFloat();

        System.out.println("Entre com a sua nota 2:");
        nota2 = entrada.nextFloat();

        System.out.println("Entre com a sua nota 3:");
        nota3 = entrada.nextFloat();

        System.out.println("Entre com a sua nota 4:");
        nota4 = entrada.nextFloat();

        float medias = (nota1 + nota2 + nota3 + nota4)/4;
        System.out.println("Sua media é: " + medias);

       if (medias >= 6){
           System.out.println("Você está aprovado, parabéns!! ");
       }
       else {
           System.out.println("Você está reprovado, melhore! ");

       }
    }
}
