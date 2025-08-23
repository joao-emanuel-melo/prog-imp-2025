import java.util.Random;
import java.util.Scanner;

public class VetorAleatorio{
    public static int TAM = 200;
    public static Random GerarAleatorio = new Random();
    public static Scanner Input = new Scanner(System.in);
    public static void main(String[]args){
        int[] vetor = new int[TAM];
        for (int i = 0; i < TAM; i++){  
            vetor[i] = GerarAleatorio.nextInt(20) +1;
        }
        
        System.out.println("Imprime os 200 primeiros números do vetor: ");
        for (int i = 0; i < 201; i++){
            System.out.print(vetor[i] + " ");
        }
        
        System.out.println("\n\nTabela de Frequência:");
        System.out.println("Número | Frequência");
        System.out.println("-------------------");
        
        for (int numero = 1; numero <= 20; numero++) {
            int contador = 0;
            for (int elemento : vetor) {
                if (elemento == numero) {
                    contador++;
                    System.out.printf(" %5d | %10d\n", numero, contador);
                }
            }
        }
            
    }
}