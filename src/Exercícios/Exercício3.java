import java.util.Scanner;

public class Exercício3 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite a quantidade que possui em dólares: ");
        double dólares = entrada.nextDouble();
        double reais = dólares * 5.42;
                System.out.println("O valor que possui em reais é: " + reais);
    }
}
