import java.util.Scanner;
public class Main {

    public static void main(String[] args){
      /*  //arithmetic operators
        int x =10;
        int y =2;
        int z, r,t,k,h;

        z = x+y;
        r = x-y;
        t = x*y;
        k = x/y;
        h = x%y;

        System.out.println(z);
        System.out.println(r);
        System.out.println(t);
        System.out.println(k);
        System.out.println(h);

        //Augmentd assignment operators
        int x =10;
        int y =3;
        //x = x+y;
        //x +=y;
        //x -=y;
        //x *=y;
        //x /=y;
        x %=y;
        System.out.println(x);
//increment and decrement operators
        int x = 1;
       // x ++; // x+=1
        x--;
        System.out.println(x);


//ORDER OF OPERATION[BOMDAS]
        double result = 3+4*(7-5)/2.0;
        System.out.println(result);

//accept user input
        //Shopping cart program
        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;
        System.out.println("What item do you want to buy?: ");
        item = scanner.next();
        System.out.println("What price for each?: ");
        price = scanner.nextDouble();
        System.out.println("How many would you like?: ");
        quantity = scanner.nextInt();

        total =price * quantity;
        System.out.println("You have bought: " +quantity+ " "+item+ " each @ " +price);
        System.out.println("Total: " +currency+ " "+total);


        scanner.close();
*/
        //Logical operators &&=AND,|| = OR, ! = NOT

        double temp = -20;
        boolean isSunny = false;
        if (temp<= 30 && temp>= 0 && isSunny){
            System.out.println("The weather is good.");
            System.out.println("It is Sunny outside.");
        }
        else if(temp<= 30 && temp >= 0 && !isSunny){
            System.out.println("The weather is good.");
            System.out.println("It is Cloudy outside.");
        }
        else if(temp > 30 || temp < 0 ){
            System.out.println("The weather is bad.");

        }

    }
}
