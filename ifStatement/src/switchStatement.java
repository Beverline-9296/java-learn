import java.util.Scanner;

public class switchStatement {
    public static void main(String[] args){
/*
        String day = "Monday";
        switch (day){
            case "Monday","Tuesday","Wednesday","Thursday","Friday" -> System.out.println("It is a weekday😒");
            case "Suturday","Sunday"  -> System.out.println("It is a weekend😒");
            default -> System.out.println(day+ " is not a day");
        }*/

       Scanner scanner = new Scanner(System.in);
       double num1;
       double num2;
       char operator;
       double result = 0;
       boolean validOperation = true;
        System.out.println("Enter the first num: ");
        num1 = scanner.nextDouble();
        System.out.println("Enter an operator(+,-,*,/,^,%): ");
        operator = scanner.next().charAt(0);
        System.out.println("Enter the Second num: ");
        num2 = scanner.nextDouble();

        switch (operator) {
            case '+' -> result = num1 + num2;
            case '-' -> result = num1 - num2;
            case '*' -> result = num1 * num2;
            case '/' -> {
                if (num2== 0){
                    System.out.println("could not devide by zero");

                }else{
                    result = num1/num2;
                }
            }
            case '^' -> result = Math.pow( num1 , num2);
            case '%' -> result = num1 % num2;
            default -> {
                System.out.println("invalid operator");
                validOperation = false;
            }
        }
        if(validOperation){
            System.out.println(result);
        }

       scanner.close();
    }
}
