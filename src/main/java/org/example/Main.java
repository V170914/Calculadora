import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int n1 = sc.nextInt();

        System.out.print("Digite outro numero: ");
        int n2 = sc.nextInt();

        System.out.println("Escolha a operação: ");
        System.out.println("1- Soma");
        System.out.println("2- Subtração");
        System.out.println("3- Divisão");
        System.out.println("4- Multiplicação");

        int opcao = sc.nextInt();

        if (opcao == 1) {
            System.out.print("Resultado: " + (n1+n2));
        }else if (opcao == 2){
            System.out.print("Resultado: " + (n1-n2));
        }
        if (opcao == 3){
            System.out.println("Resultado: " + (n1 / n2));
        } else if (opcao == 4) {
            System.out.println("Resultado: " + (n1*n2));
        }

    }
}