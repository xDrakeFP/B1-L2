    import java.util.Scanner;
public class Es2 {
public static void main (String[] args){
Scanner scanner = new Scanner(System.in);

System.out.println("Inserisci un numero intero");
int numero = Integer.parseInt(scanner.nextLine());


switch (numero) {
    case 0:{
        System.out.println("0 : Stampa avvenuta con successo!");
                break;
    }
    case 1:{
        System.out.println("1 : Stampa avvenuta con successo!");
                break;
    }
    case 2:{
        System.out.println("2 : Stampa avvenuta con successo!");
                break;
    }
    case 3:{
        System.out.println("3 : Stampa avvenuta con successo!");
                break;
    }
    default:{
        System.out.println("Stampa non avvenuta, il numero inserito è troppo grande");
    }
}

}


}
