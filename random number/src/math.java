import java.util.Random;
import java.util.Scanner;

public class math {
    public static void main(String[] args){
 /*      //System.out.println(Math.PI);
       // System.out.println(Math.E);
//math methods
        //double
        double result;
        result = Math.pow(2,2);//square
        result = Math.abs(-5);// the positive value
        result= Math.sqrt(9);//square root
        result = Math.round(3.567); //round the value
        result = Math.ceil(3.567);//round up
        result = Math.floor(3.123); //round down
        result = Math.max(10,20);//maximum value
        result = Math.min(10,20);//minimum value
        System.out.println(result);*/

        Scanner scanner= new Scanner(System.in);
        /*
        //find the hypotenuse of a triangle CI= math.sqrt(a^2 +b^2)
        double a,b,c;
        System.out.println("Enter the lengthof side A: ");
        a = scanner.nextDouble();
        System.out.println("Enter the length of side B: ");
        b=scanner.nextDouble();

        c = Math.sqrt(Math.pow(a,2)) + (Math.pow(b,2));

        System.out.println("Hypotenuse = "+c);

//circumfrence = 2* Math.PI* radius
//area = Math.PI*Math.pow(radius,2);
//volume = (4.0/3.0)* Math.PI*Math.pow(radius,3)
        double radius,area,volume,circumfarence;
        System.out.println("Enter Radius: ");
        radius = scanner.nextDouble();
        circumfarence = 2* Math.PI* radius;
        System.out.printf("Circumfarence: %.1f\n",circumfarence);
        area = Math.PI*Math.pow(radius,2);
        System.out.println("Area: "+area);
        volume = (4.0/3.0)* Math.PI*Math.pow(radius,3);
        System.out.println("Volume: "+volume);*/

        // compound interest
        double principle;
        double rate;
        int time;
        int year;
        double amount;

        System.out.println("Enter the principle amount: ");
        principle= scanner.nextDouble();
        System.out.println("Enter the intrest Rate(%)");
        rate = scanner.nextDouble() /100;
        System.out.println("Enter the number of time compounded in year: ");
        time = scanner.nextInt();
        System.out.println("Enter the number of years:");
        year = scanner.nextInt();

        amount = principle* Math.pow(1+rate / time, time * year);
        System.out.println("The amount is: "+amount );



        scanner.close();


    }
}
