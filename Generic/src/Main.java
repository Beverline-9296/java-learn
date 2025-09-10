import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        //Generics = A concept where you can write a class, interface or method that is compatible with
        //           different datatypes.
        // things we need (<t> type parameter placeholder that gets replaced with real time
         //                <string>   type argument(specifies the type)

        /*//example of the generic is arraylist
        ArrayList<String> fruits = new ArrayList<>();

        fruits.add("Banana");
        fruits.add("Banana");
        fruits.add("Banana");
        //EXAMPLE ONE
        Box<String> box = new Box<>();// type argument can be boolean,integer,double
        box.setItem("Banana");
        System.out.println(box.getItem());*/

        Product<String,Double> product1 = new Product<>("Banana", 20.50);
        System.out.println(product1.getItem());
        System.out.println(product1.getPrice());

        Product<String,Integer> product2 = new Product<>("Banana", 30);
        System.out.println(product2.getItem());
        System.out.println(product2.getPrice());

    }
}