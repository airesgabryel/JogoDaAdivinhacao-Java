import java.util.Scanner;
import java.util.Random;
void main() {
    Scanner leitura = new Scanner(System.in);
    Random gerador = new Random();

    int numeroAleatorio  = gerador.nextInt(100);
    int comparador;
    //System.out.println(numeroAleatorio);

    for (int i = 1; i <= 5; i++) {
        System.out.println("Entre com a " + i + " tentativa");
        comparador = leitura.nextInt();

        if(comparador == numeroAleatorio){
            System.out.println("Você acertou!");
            break;
        }
        else if(numeroAleatorio > comparador) {
            System.out.println("O numero é maior que " + comparador);
        }
        else{
            System.out.println("O numero é menor que " + comparador);
        }

        if (i == 5 && comparador != numeroAleatorio){
            System.out.println("Tentativas excedidas! :(");
        }
    }

}
