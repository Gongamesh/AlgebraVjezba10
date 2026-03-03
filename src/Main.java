import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        try(Scanner input = new Scanner(System.in)) {
            System.out.println("Unesite zeljeni broj.");
            int broj = input.nextInt();
            System.out.println(String.format("Faktorijel broja %d je: %d", broj, faktorijel(broj)));
        } catch (InputMismatchException e) {
            System.out.println("Pogresan unos: ");
        } catch (IllegalArgumentException e) {
            System.out.println("Broj je negativan: " + e.getMessage());
        } finally {
            System.out.println("Racunanje zavrseno.");
        }

    }

    public static int faktorijel(int broj) throws IllegalArgumentException {
        if(broj < 0) {
            throw new IllegalArgumentException("Broj ne smije biti negativan.");
        }

        if(broj <= 1) {
            return 1;
        } else {
            return broj * faktorijel(broj-1);
        }
    }
}
