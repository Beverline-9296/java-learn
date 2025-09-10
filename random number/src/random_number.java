//import for random number
import java.util.Random;
public class random_number {
    public static void main(String[] args){
       Random random = new Random();


       int number;
       double num;
       boolean isHeads;
       //for int
       number = random.nextInt(1,7);
        System.out.println(number);

        //for double
        num = random.nextInt(1,7);
        System.out.println(num);
        //for boolean
        isHeads = random.nextBoolean();
        System.out.println(isHeads);
    }
}
