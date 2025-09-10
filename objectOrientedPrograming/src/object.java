import java.util.Random;
import java.util.Scanner;

public class object {
    public static void main(String[] args){
        //object = an entity that holds data(attributes) and can perform action

        Car car = new Car();
        /*
        car.isRunning = true;
        System.out.println(car.make);
        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.price);
        System.out.println(car.isRunning);

        System.out.println(car.isRunning);
        car.start();
        System.out.println(car.isRunning);
        car.stop();
        System.out.println(car.isRunning);

        car.drive();
        car.brake();
*/       //.toString()
        //.toString method inherited from the object class used to return a string
        // representation of an object
        //By default it returns the hash code as a unique identifier
        // it can be overridden to provide a meaningful default

        System.out.println(car);
    }
}
