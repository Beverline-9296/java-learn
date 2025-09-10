public class Main {
    public static void main(String[] args) {
       // Method overriding  = when a subclass provides its own implimentation of a method
       //         that is already define
       //         allow for code reusability and give specific implimentation

        Dog dog = new Dog();
        Cat cat = new Cat();
        Fish fish = new Fish();

        dog.move();
        cat.move();
        fish.move();
    }
}