
public class Main {
    public static void main(String[] args) {
        //inheritance = one class inherits the attributes and the methods form another class

        Dog dog = new Dog();
        Cat cat  = new Cat();
        Plant plant = new Plant();

        System.out.println(dog.isAlive);
        System.out.println(dog.lives);
        dog.speak();
        dog.eat();
        System.out.println(dog.isAlive);
        System.out.println(cat.lives);
        cat.speak();
        cat.eat();

        System.out.println(plant.isAlive);
        plant.photosynthesis();
    }
}