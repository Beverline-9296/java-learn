import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Learn variables in java
        /*
        Variables - a reusable container for value
                    a varivle behaves as if it was the value it contains
         primitive = simple value stored directly in the memory(stack) eg. int, double,char,boolean
         Reference = memort address(stack) that points to the (heap)eg. string, array, object
 /*
//interger
        int age = 22; //int age - is declaration int age = 22 is assignment
        System.out.println(age);
        int year = 2025;
        System.out.println("the year is " + year);
//double-decimal number
        double price = 19.99;
        double temperature = 13.5;
        System.out.println("The banana price is Ksh. " + price);
        System.out.println(temperature);
//char
        char grade = 'A';
        char symbol = '?';
        char Currency = '$';

        System.out.println(grade);
        System.out.println(symbol);
        System.out.println(Currency);

//boolean
        boolean isStudent = true;
        boolean forSale = false;
        System.out.println(isStudent);

//strings
        String name = "Beverline omondi";
        String email = "beverline123@gmail.com";
        System.out.println(email);
        System.out.println("Hello " + name);
        System.out.println("Your choice is a "+isStudent+ " " +year+ " " +age);
        System.out.println("Hello " +name+ " you are "+age+" years old. The temperature around you is "+temperature+ " you got a mean grade of "+grade+ " and your email is "+email);
    */
// how to accept user output in Java
//scanner is an object that allow us to accept user input in java
//import it first
//import java.util.Scanner;

       /*  Scanner scanner = new Scanner(System.in);
       // string
        System.out.println("Enter your name: ");
        String name = scanner.nextLine();
        //int
        System.out.println("Enter your age: ");
        int age = scanner.nextInt();
        //double
        System.out.println("Enter your gpa: ");
        double gpa = scanner.nextDouble();
        //boolean
        System.out.println("Your are student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();

        System.out.println("Hello "+name +" You are "+age+" years old. Your gpa is "+gpa+" And you're a student "+isStudent);
        scanner.close();
*/
/*
//calculate the area of rectangle
        double width =0;
        double height =0;
        double area =0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your width: ");
        width = scanner.nextDouble();
        System.out.println("Enter your height: ");
        height = scanner.nextDouble();
        area = width * height;
        System.out.println("Area is: "+ area + " cm");

        scanner.close();
*/

        //Mad libs Game
        Scanner scanner = new Scanner(System.in);
        String adjective1;
        String noun1;
        String adjective2;
        String verb1;
        String adjective3;
        System.out.println("Enter an adjective(description): ");
        adjective1 = scanner.nextLine();
        System.out.println("Enter a noun(animal/person: ");
        noun1 = scanner.nextLine();
        System.out.println("Enter an adjective(description): ");
        adjective2 = scanner.nextLine();
        System.out.println("Enter a verb ending with ing(action): ");
        verb1 = scanner.nextLine();
        System.out.println("Enter an adjective(description): ");
        adjective3 = scanner.nextLine();


        System.out.println("Today i went to a "+adjective1+" zoo");
        System.out.println("In an exhibit, I saw "+ noun1+ ".");
        System.out.println(noun1+ " was " +adjective2+ " and " +verb1+ "!");
        System.out.println("I was "+adjective3+ "!");

        scanner.close();
    }
}
