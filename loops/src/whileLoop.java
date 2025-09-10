import java.util.Random;
import java.util.Scanner;

public class whileLoop {
    public static void main(String[] args){
        //while loop
        Scanner scanner = new Scanner(System.in);
        /*String name= "";

        while(name.isEmpty()){
            System.out.println("Enter your name: ");
            name= scanner.nextLine();
        }
        System.out.println("Hello, "+ name);*/

        //Example 2
        String response ="";
/*
        while(!response.equals("Q")){
            System.out.println("You are playing a game");
            System.out.println("Press Q to quit");
            response = scanner.next().toUpperCase();
        }
        System.out.println("You have Quit the game ");


        //do while loop
        do{
            System.out.println("You are playing a game");
            System.out.println("Press Q to quit");
            response = scanner.next().toUpperCase();
        }while(!response.equals("Q"));

        System.out.println("You have Quit the game ");*/

       // number quessing game

       Random random = new Random();

       int guess;
       int attempts = 0;
       int min = 1;
       int max = 100;
       int randonNumber = random.nextInt(min,max+ 1);
        System.out.println("Number Guessing game");
        System.out.println("Guess a number bettween 1-100: ");


        do {
            System.out.println("Enter a guess: ");
            guess = scanner.nextInt();
            attempts++;
            if(guess < randonNumber){
                System.out.println("Too Low try again");
            }else if(guess > randonNumber){
                System.out.println("Too High try again");
            }else{
                System.out.println("Corect! The numberv was "+randonNumber);
                System.out.println("Total guess was: "+ attempts);
            }
        }while (guess != randonNumber);

        scanner.close();
    }
}
