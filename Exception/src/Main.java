import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //Exception = an event that interrupts the normal flow of a program
        /*        Surrounds any  dangerous code with a try{},catch{} and finally{}*/

        //Arithmetic
        //try with resources
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();
            System.out.println(number);

        } catch (InputMismatchException e) {
            System.out.println("That wasn't a number.");

        } catch (ArithmeticException e) {
            System.out.println("You can't divide number with zero");
        } catch (Exception e) {
            //safenet
            System.out.println("Something went wrong");
        } finally {
            System.out.println("This always execute.");
        }

    }
}