

public class Main {
    public static void main(String[] args) {

        //Composition = Represents a "Part-of" relationship between objects.
        //               For example, an engine is part of  a car
        //                allows complex objects to be constructed from smaller objects


        Car car = new Car("Toyota",2025,"V8");

        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.engine.type);

        car.start();
    }
}