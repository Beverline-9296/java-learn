
public class Main {
    public static void main(String[] args) {

        //Polymorphism objects can  identify as other objects
        //object can be treated as object of a common superclass

        Car car = new Car();
        Bike bike = new Bike();
        Boat boat = new Boat();
        //car.go();
        //bike.go();
        //boat.go();

        Vehicle[] vehicles = {car,bike,boat};
        for(Vehicle vehicle : vehicles){
            vehicle.go();
        }

    }
}