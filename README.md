# Jogo de Adivinhação em Java

Este é um projeto simples em Java que implementa um jogo de adivinhação de números. O objetivo é demonstrar conceitos básicos da linguagem, como o uso de loops, condicionais, entrada de dados do usuário e geração de números aleatórios.

## 🎮 Como Funciona o Jogo

O programa gera um número secreto aleatório entre 0 e 100. O jogador tem **5 tentativas** para adivinhar qual é esse número.

A cada palpite, o sistema informa se o número secreto é **maior** ou **menor** que o valor inserido.

-   Se o jogador acertar o número, uma mensagem de "Você acertou!" é exibida e o jogo termina.
-   Se o jogador não conseguir adivinhar o número dentro das 5 tentativas, uma mensagem de "Tentativas excedidas! :(" é mostrada, e o jogo acaba.

## 📄 Código-Fonte

Aqui está o código principal do jogo:

```java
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
````
---

Desenvolvido por **[Gabryel Aires](https://www.linkedin.com/in/airesgabryel/)** 