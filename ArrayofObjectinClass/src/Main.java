public class Main {
    public static void main(String[] args){
      /* Car car1 = new Car("Ford","Blue");
        Car car2 = new Car("Benz","White");
        Car car3 = new Car("Toyota","Black");
*/
        /* anonymous object */
        Car[] cars ={new Car("Ford","Blue"),
                new Car("Benz","White"),
                new Car("Toyota","Black") };
        //Car[] cars = {car1,car2,car3};
/*
        for (int i = 0; i< cars.length;i++){
            cars[i].drive();
        }*/

        for(Car car:cars){
            car.drive();
        }
    }

}
