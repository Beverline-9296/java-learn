import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;

public class Arraylist {

    public static void main(String[] args){
     /*  //ArrayList = a resizeable array that stores object(Autoboxing).
        //             Array are fixed in size but arrayList can change

        //add method is yous to add element in array list
       ArrayList<Integer> list = new ArrayList<>();
       list.add(5);
       list.add(4);
       list.add(9);
        System.out.println(list);

        ArrayList<Double> has = new ArrayList<>();
        has.add(3.56);
        has.add(6.09);
        has.add(12.4);

        System.out.println(has);

        ArrayList<String> fruits= new ArrayList<>();
        fruits.add("Mango");
        fruits.add("Banana");
        fruits.add("Ovacado");
        fruits.add("Orange");
        System.out.println(fruits);

        //to remove element from arrayList use remove element
        fruits.remove(0);
        System.out.println(fruits);

        //to replace an element in array you use set method
        fruits.set(2,"Pineapple");
        System.out.println(fruits);

        //to get element in a specific index you can use get method
        System.out.println(fruits.get(2));

        //to get the number of values in arrayList
        System.out.println(fruits.size());
        // to sort your arrayList
        Collections.sort(fruits);
        System.out.println(fruits);

        //use for loop to iterate through the element in array
        for(String fruit:fruits){
            System.out.println(fruit);
        }
*/
        Scanner scanner = new Scanner(System.in);
        ArrayList<String> foods = new ArrayList<>();

        System.out.print("Enter the number of food you would like:");
         int numOfFood = scanner.nextInt();
        scanner.nextLine();
        for(int i = 1;i<= numOfFood;i++){
            System.out.print("Enter food number "+ i +": ");
            String food = scanner.nextLine();
            foods.add(food);
        }
        System.out.println(foods);

        scanner.close();
    }
}
