import Carros.Carros;
import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

public class CadastroDeCarros {
    static void main(String[] args) {

        Carros[] carro = new Carros[50];

        Scanner scanner = new Scanner(System.in);

        int quantidade = 0;

        System.out.println("Quantos carros deseja cadastrar?: ");
        quantidade = scanner.nextInt();

        while (quantidade < 1 || quantidade > 50) {
            System.out.println("Digite uma quantidade entre 1 e 50: ");
            quantidade = scanner.nextInt();
        }


        for ( int x = 0; x < quantidade; x++){
            Carros carros1 = new Carros();

            System.out.println("Digite o nome do carro: ");
            carros1.nome = scanner.next();

            System.out.println("Digite o preço do carro:");
            carros1.preco = scanner.nextDouble();

            carro[x] = carros1;
        }

        double SomaDosPrecos = 0;

        System.out.println("###########LISTA DOS CARROS###########");

        for(int x = 0; x < quantidade; x++){

            System.out.println("nome: "+carro[x].nome+"\npreço: "+carro[x].preco);
            System.out.println();


            SomaDosPrecos += carro[x].preco;
        }

        System.out.printf("Soma dos preços R$ %.2f%n",SomaDosPrecos);
        System.out.println("Quantidade de carros cadastrados: "+quantidade);
        System.out.println();







    }
}
