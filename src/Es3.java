import java.util.Scanner;

public class Es3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Inserisci una parola o una frase (per terminare inserisci \":q\")");
        String input = "";
while(!input.equals(":q")) {
   input = scanner.nextLine();
    String fraseSep = String.join(", ", input.split(""));
    System.out.println("Frase Separata: "+fraseSep);

}
System.out.println (":q anche a te");



        scanner.close();

    }
}
