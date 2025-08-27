import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o valor do produto:");
        double valor = entrada.nextDouble();
        System.out.println("Digite a quantidade de produto:");
        int quantidade = entrada.nextInt();

        double total = valor * quantidade;
                System.out.println("O valor total comprado é:" + total);



    }
}