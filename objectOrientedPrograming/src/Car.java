public class Car {
    String make = "Benz";
    String model = "Mustang";
    int year = 2025;
    double price = 9000000.00;
    boolean isRunning = false;

    void start(){
        isRunning = true;
        System.out.println("You start the engine");
    }
    void  stop(){
        isRunning = false;
        System.out.println("You stop the engine");
    }
    void  drive(){

        System.out.println("You drive the "+model);
    }
    void  brake(){

        System.out.println("You brake the "+model);
    }
    @Override
    public String toString(){
        return this.model+" "+this.make+" "+this.year+" "+this.price+" "+ this.isRunning;
    }
}
