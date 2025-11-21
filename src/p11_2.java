import java.util.Locale;
import java.util.Scanner;

public class p11_2 {
    static void main() {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("Seja bem vindo ao caixa do supermercado!");
        System.out.println("Passe os produtos, e siga as ordens abaixo para descubrir o valor final de sua compra!\n");
        char resposta;
        double total = 0.0;

        do{
            System.out.println("Digite o preco do produto: ");
            double preco = sc.nextDouble();
            total += preco;
            System.out.println("Deseja continuar? (s/n)");
            resposta = sc.next().charAt(0);
        } while (resposta != 'n');

        System.out.printf("O valor total a ser pago e de: %.2f%n", total);

        sc.close();
    }
}