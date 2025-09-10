import java.util.Scanner;
public class ternaryOperator {
    public static void main (String[] args){
        /*//ternary operator? = Return 1 of 2 values if a condition is true
        // variable = (condition) ? ifTrue:ifFalse;
        int score = 70;
        int number = 3;
        int hour = 13;
        String passOrFail = (score >= 60) ?"PASS": "FAIL";
        System.out.println(passOrFail);
        //even or odd
        String evenOrOdd = (number%2==0) ? "EVEN":"ODD";
        System.out.println(evenOrOdd);
        //time
        String timeOfDay = (hour>= 12) ?"PM":"AM";
        System.out.println(timeOfDay);*/
        //temperature
        Scanner scanner =new Scanner(System.in);
        double temp;
        double newTemp;
        String unit;
        System.out.println("Enter the temperature");
        temp = scanner.nextDouble();
        System.out.println("Convert to Celsius of Fahrenheit? (C or F) ");
        unit = scanner.next().toUpperCase();

        newTemp = (unit.equals("C")) ? (temp - 32) *5/9 :(temp *5/9) +32;
        System.out.printf("%.1f%s",newTemp, unit);

        scanner.close();

    }
}
