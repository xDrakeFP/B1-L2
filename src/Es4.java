import java.util.Scanner;


public class Es4 {
public static void main (String[] args){
    Scanner scanner = new Scanner(System.in);
    System.out.println("Inserisci un numero");
    int numero = Integer.parseInt(scanner.nextLine());
    for (;numero > 0;numero--){
        System.out.println(numero);
    }
scanner.close();
}
}
