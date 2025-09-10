import java.util.Scanner;
public class Main {

    public static void main(String[] args){
        //if statement = performs a block of code if its condition is true

/*
        int age = 14;

        if(age >= 18){
            System.out.println("You are an adult");
        }
        else if (age < 0) {
            System.out.println("you're not been born yet");

        } else if (age==0) {
            System.out.println("you are a baby");

        } else if (age >= 65) {
            System.out.println("You are senior");

        } else{
            System.out.println("You're a child");
        }

// ask for user input
        Scanner scanner =new Scanner(System.in);
        int age;
        String name;
        boolean isStudent;
        System.out.println("enter your name: ");
        name= scanner.nextLine();
        System.out.println("Enter your age: ");
        age= scanner.nextInt();
        System.out.println("Are you a student(true/false): ");
        isStudent = scanner.nextBoolean();
        //if for testing name
        if(name.isEmpty()){
            System.out.println("You didn't enter your name!");
        }else{
            System.out.println("Welcome "+name);
        }

        //if for testing age
        if (age >= 65) {
            System.out.println("You are senior");

        }
        else if(age >= 18){
            System.out.println("You are an adult");
        }else if(age ==0){
            System.out.println("You're a baby");
        } else if (age < 0) {
            System.out.println("you haven't been born yet ");
        }
        else  {
            System.out.println("You're a child");
        }

        //if for testing boolen
        if(isStudent){
            System.out.println("You're a student!");
        }else{
            System.out.println("You are not a student");
        }
*/
        //WEIGHT CONVERSION PROGRAM

        Scanner scanner =new Scanner(System.in);

        double weight;
        double newweight;
        int choice;

        System.out.println("Weight conversion program");
        System.out.println("1: Convert lbs to kgs");
        System.out.println("2: Convert Kgs to lbs");
        System.out.println("Choose an option: ");
        choice = scanner.nextInt();

        if (choice == 1){
            System.out.println("Enter the weight in lbs: ");
            weight = scanner.nextDouble();
            newweight = weight *0.453592;
            System.out.printf("The new weight in Kgs is: %.2f kgs ",newweight);
        }
        else if (choice == 2){
            System.out.println("Enter the weight in kgs: ");
            weight = scanner.nextDouble();
            newweight = weight * 2.20462;
            System.out.printf("The new weight in lbs is:%.2f lbs ",newweight);
        }
        else{
            System.out.println("Invalid choice");
        }
        scanner.close();
    }
}
