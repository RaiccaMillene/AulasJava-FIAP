import java.util.Scanner;
public class SetimoExercicio {
    public static void main(String args[]) {
        Scanner entrada = new Scanner(System.in);

        float raio;

        System.out.println("Informe o raio do círculo: ");
        raio = entrada.nextFloat();

        float area = (float) (Math.PI * Math.pow(raio, 2));
        float perimetro = (float) (2 * Math.PI * raio);


        System.out.println("Esta é sua área: " + area);
        System.out.println("Este é seu perímetro: " + perimetro);}
}
