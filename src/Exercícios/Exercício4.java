import java.util.Scanner;

public class Exercício4 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o valor da base de um triângulo: ");
        double valorbase = entrada.nextDouble();
        System.out.println("Digite o valor da altura do triângulo: ");
        double valoraltura = entrada.nextDouble();
        double area = (valorbase * valoraltura)/2;
        System.out.println("A base do triângulo é: " + area);

    }
}
