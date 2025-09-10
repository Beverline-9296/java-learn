
public class Main {
    public static void main(String[] args) {
        //anonymous class = a class that doesn't have a name. Cannot be reused.
        //                  Add custom behavior without having to create a new class.
        //                  Often used for time uses(Timer task, Runnable, callbacks)

        Dog dog1 = new Dog();
        //anonymous class how it is created
        Dog dog2 = new Dog(){
            @Override
            void speak(){
                System.out.println("Scooby doo says *ruh Roh*");
            }
        };
        dog1.speak();
        dog2.speak();
    }
}