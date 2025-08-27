import java.util.Scanner;

public class Exercicio2 {

    public static void main(String[] args) {
        Scanner entrada =  new Scanner(System.in);
        System.out.println("Digite um número: ");
        double numero = entrada.nextDouble();
        double metade = numero /2;
        System.out.println("A metade deste número é: " + metade);
    }

}
