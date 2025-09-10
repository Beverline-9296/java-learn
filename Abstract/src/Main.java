
public class Main {
    public static void main(String[] args) {

        //Abstract = used to define abstract classes and methods
        // Abstraction is the process of hiding implementation details and showing only the essential features

        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(4,5);
        Rectangle rectangle = new Rectangle(2,10);


         circle.display();
         System.out.printf("The are of a circle is %.2f:\n ",circle.area());
         triangle.display();
         System.out.printf("The are of a triangle is %.2f:\n ",triangle.area());
         rectangle.display();
         System.out.printf("The area of a rectangle is %.2f: ",rectangle.area());
    }
}