
public class Exemplo02{
    public static int TAM = 100;
    public static void main(String[]args){
        int[] vetor = new int[TAM];
        for (int i = 1; i < TAM; i++){
            System.out.print(i + ",");
       }
       for (int i = 0; i < 100; i++){
            System.out.print(i + ",");
       }

       for (int i = 0; i < 100; i++);
        System.out.print(i + ",");
    }
}