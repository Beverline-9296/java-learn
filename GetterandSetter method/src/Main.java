public class Main {
    public static void main(String[] args) {
        // they help protected data and add rules for accessing or modifying them
        //GETTERS METHODS THAT MAKE A FIELD READABLE
        //SETTERS METHOD THAT MAKE A FIELD WRITABLE

        Car car = new Car("Ford","Blue",100000);

        car.setModel("Benz");
        car.setColor("Yellow");
        car.setPrice(20000000);

        System.out.println(car.getModel()+" "+ car.getColor()+" "+car.getPrice());


    }

}