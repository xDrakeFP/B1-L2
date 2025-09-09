import java.util.Scanner;

public class Es1 {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci una parola o una frase");
        String frase = scanner.nextLine();
        boolean pari = stringaPariDispari(frase);

        if (pari) {
            System.out.println("Il numero di caratteri della stringa \"" + frase + "\" è pari (" + frase.length() + ")");
        } else {
            System.out.println("Il numero di caratteri della stringa \"" + frase + "\" è dispari (" + frase.length() + ")");
        }

        System.out.println("Inserisci un anno");
        int anno = Integer.parseInt(scanner.nextLine());
        boolean bisestile = annoBisestile(anno);

        if (bisestile) {
            System.out.println("L'anno " + anno + " è bisestile");
        } else {
            System.out.println("L'anno " + anno + " non è bisestile");
        }
        scanner.close();
    }

    public static boolean stringaPariDispari(String frase) {
        return frase.length() % 2 == 0;
    }

    public static boolean annoBisestile(int anno) {
        if (anno % 4 == 0) {
            if (anno % 100 == 0 && anno % 400 != 0) {
                return false;
            } else {
                return true;
            }
        } else {
            return false;
        }
    }
}
