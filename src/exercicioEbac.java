import java.util.Scanner;

public class exercicioEbac {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite a quantidade de linhas da sua matriz: ");
        int linhas = scanner.nextInt();

        System.out.println("Digite a quantidade de colunas da sua matriz: ");
        int colunas = scanner.nextInt();

        int[][] matriz = new int[linhas][colunas];

        System.out.printf("VAMOS PREENCHER UMA MATRIZ %d x %d: \n", linhas, colunas);

        for(int x = 0; x < matriz.length; x++){
            for(int j = 0; j < matriz[x].length; j++){
                System.out.println("Digite um numero para preencher a posição: "+ x + " x "+ j);
                matriz[x][j] = scanner.nextInt();
            }
        }

        for(int x = 0; x < matriz.length; x++){
            for(int j = 0; j < matriz[x].length; j++){
                System.out.print(matriz[x][j] + " ");
            }
            System.out.println();
        }

        for(int[]linha : matriz){
            int somadaslinhas = 0;
            for(int valorcolunas : linha){

                somadaslinhas += valorcolunas;
            }
            double media = (double) somadaslinhas / colunas;

            System.out.print("A soma total da linha é:" + somadaslinhas +"\n");
            System.out.println("A média da linha é: "+ media);
            System.out.println();
        }


    }
}
