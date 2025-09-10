import java.util.Arrays;
import java.util.Scanner;

public class array {
    public static void main(String[] args){
/*
        // Array = a collection of value of the same datatype
        String[] fruits = {"Apple","Orange","Banana","Coconut"};
        // To change an index in array
        //fruits[1] = "pineapple";
        //to find the length of array
        //int numOfFruits =fruits.length;
       // System.out.println(numOfFruits);
        //System.out.println(fruits[1]);
        // sort the array alphabetically
        //        Arrays.sort(fruits);
        //        //replace all the element with a new value
               Arrays.fill(fruits, "pineapple");
        //print all the element in array
        for (int i=0;i<fruits.length;i++){
           System.out.println(fruits[i]);
        }

        //Enter user value into array
        Scanner scanner = new Scanner(System.in);
        //String[] foods = new String[3];
        String[] foods;
        int size;
        System.out.println("What number of food do you want?: ");
        size = scanner.nextInt();
        scanner.nextLine();

        foods = new String[size];
        for (int i=0;i< foods.length;i++){
            System.out.println("Enter a food: ");
            foods[i] = scanner.nextLine();
        }
        for(String food: foods){
            System.out.print(food+" ");
        }


        scanner.close();
        // search element through array
        //integer
        int[] numbers = {1,3,4,5,7,8,9,2};
        int target = 20;
        boolean isFound= false;
        for (int i=0;i< numbers.length;i++){
            if (target ==numbers[i]){
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }
        if (!isFound){
            System.out.println("Element not found in the array");
        }
        //string

        Scanner scanner = new Scanner(System.in);
        String [] fruits = {"apple","orange","banana"};
        boolean isFound= false;
        String target;
        System.out.print("Enter a fruit to search for: ");
        target = scanner.nextLine();

        for (int i=0;i< fruits.length;i++){
            if (fruits[i].equals(target)){
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }
        if (!isFound){
            System.out.println("Element not found in the array");
        }

        scanner.close();

        //TWO DIMENTION ARRAY 2D USEFUL FOR STORING A MATRIX OF DATA

        String[] fruits = {"apple","orange","banana"};
        String[] vegetables = {"potato","onion","carrot"};
        String[] meats = {"chicken","pork","beef","fish"};
        String[][] groceries = {fruits,vegetables,meats};

        //to change an element in array
        fruits[0]="pineaple";

        for (String[] foods : groceries){
            for(String food : foods){
                System.out.print(food + " ");

            }
            System.out.println();
        }


        //MINI PROJECT
        char[][] telephone = {{'1', '2', '3'},
                              {'4','5','6'},
                              {'7','8','9'},
                              {'*','0','#'}};

        for (char[] row : telephone){
            for (char number: row){
                System.out.print(number+ " ");
            }
            System.out.println();
        }
*/
        //java quiz game
        //question array[]
        String[] questions={"What is the main function of routers?",
                            "Which part of the computer is considered the brain?",
                            "What year was Facebook launched?",
                             "Who is known as the father of computer?",
                             "What was the first programing language?"};
        //options zd array
        String[][] options = {{"1. Storing files","2. Encrypting data","3. Directing internet traffic", "4. Managing passwords "},
                              {"1. CPU","2. Hard Drive","3. RAM","4. GPU"},
                              {"1. 2000 ","2. 2004","3. 2006","4. 2008 "},
                              {"1. Steve jobs","2. Bill Gates","3. Alan Turing","4. Charles Babbage"},
                              {"1. COBOL","2. C","3. Fortran","4. Assembly"}};
        //declare variable
        int [] answers = {3,1,2,4,3};
        int score = 0;
        int guess;
        Scanner scanner = new Scanner(System.in);
        //display welcome message
        System.out.println("*******************************");
        System.out.println("Welcome to the java quiz game!");
        System.out.println("*******************************");
        // question(loop)
        for (int i = 0;i< questions.length;i++){
            System.out.println(questions[i]);
            // list option
            for (String option: options[i]){
                System.out.println(option);
            }

            //get guess from user
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();
            //check our guess
            if (guess == answers[i]){
                System.out.println("********");
                System.out.println("CORRECT!");
                System.out.println("********");
                score ++;

            }else{
                System.out.println("********");
                System.out.println("INCORRECT");
                System.out.println("********");
            }
        }
        // display final score
        System.out.println("Your final score is: "+score+" out of "+ questions.length);

        scanner.close();

    }

}

