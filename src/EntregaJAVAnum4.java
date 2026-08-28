import java.util.Scanner;

public class EntregaJAVAnum4 {
    public static void main(String[] args) {

        /*Escreva um programa que peça ao usuário um número e calcule a tabuada desse número utilizando um loop while.

        Crie um programa que simule um menu de opções utilizando o laço do-while, com as opções abaixo:
                Opcão 1: Continuar.
                Opção 2: Sair.

                Caso o usuário escolha a opção continuar, peça em seguida para ele escrever uma palavra ou uma frase.
        Imprima essa frase no console.

                Caso o usuário escolha a opção sair, imprima a frase "Obrigado por utilizar o nosso sistema, espero que tenha gostado." e encerre o programa.

        Envie o link do repositório no GitHub que tenha esse projeto no campo entrega para que nossos tutores possam corrigi-la.
                Observação: O menu com as opções deve se repetir até que o usuário escolha sair.*/

        resolucao();

    }

    public static void resolucao() {

        Scanner sc = new Scanner(System.in);

        int numeUsuario, numTabuada, resultado, contador = 1, contsair;
        String fraseUsuario;

        System.out.println("Digite o número base: ");
        numeUsuario = sc.nextInt();

        System.out.println("Digite quantas vezes deseja multiplicá-lo: ");
        numTabuada = sc.nextInt();

        while (contador <= numTabuada) {
            resultado = numeUsuario * contador;
            System.out.println(numeUsuario + " * " + contador + " = " + resultado);
            contador++;
        }

        do {
            System.out.println("Digite 1 para Continuar ou 2 para Sair: ");
            contsair = sc.nextInt();
            sc.nextLine(); // Obs: Usar essa bomba pra consumir o ENTER

            if (contsair == 1) {
                System.out.println("Digite uma palavra ou uma frase: ");
                fraseUsuario = sc.nextLine();

                System.out.println("Sua frase é: " + fraseUsuario);
            } else if(contsair == 2) {
                System.out.println("Obrigado por utilizar o nosso sistema, espero que tenha gostado!");
            } else {
                System.out.println("Opção inválida, tente novamente!");
            }

        } while (contsair != 2);
        sc.close();
    }
}
