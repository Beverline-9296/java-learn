import java.util.Scanner;

public class forloop {
    public static void main(String[] args) throws InterruptedException{
        /*//for loop
        for(int i = 0;i < 10; i++){
            System.out.println("yes");
        }
        int start = 10;
        //print happy new year
        for(int i = start;i > 0; i --){
            System.out.println(i);
            Thread.sleep(1000);
        }
        System.out.println("Happy New Year");

        //BREAK
        for(int i = 0;i < 10; i++){

            if(i == 5){
                break;
            }
            System.out.print(i+ " ");
        }
        //CONTINUE
        for(int i = 0;i < 10; i++){

            if(i == 5){
                continue;
            }
            System.out.print(i+ " ");
        }


        //NESTED LOOPS
        for(int i = 1;i <= 3; i++){
            for(int j = 1;j <= 9; j++) {
                System.out.print(j+ " ");
            }
            System.out.println();
        }*/

        Scanner scanner = new Scanner(System.in);
        int row;
        int columns;
        char symbol;

        System.out.println("Enter the number of Rows: ");
        row = scanner.nextInt();
        System.out.println("Enter the number of columns: ");
        columns = scanner.nextInt();
        System.out.println("Enter the Symbol to use: ");
        symbol = scanner.next().charAt(0);

        for(int i = 0;i < row;i++){
            for(int j = 0; j< columns;j++){
                System.out.print(symbol);
            }
            System.out.println();
        }

    }
}
