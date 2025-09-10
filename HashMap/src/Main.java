import java.util.HashMap;

public class Main {
    public static void main(String[] args) {

        //HashMap = a data structure that stores key-values pairs
         //           Keys are unique, but values can be duplicated
        //            Doesn't maintain any order but is memory efficient
        //            hashMap<key,Value>
        HashMap<String,Double> map = new HashMap<>();
        //add element
        map.put("Banana", 6.50);
        map.put("Orange", 5.50);
        map.put("Apple", 3.50);
        System.out.println(map);
        //remove element
        map.remove("Banana");
        System.out.println(map);
        //to get the value associated with the key get() method
        System.out.println(map.get("Apple"));
        //check to see if the key exist
        System.out.println(map.containsKey("Banana"));
        //check to see if the value exist
        System.out.println(map.containsValue(5.50));
        //return the size of the map
        System.out.println(map.size());
        //to print each key and value in a new line using for loop
        for(String key: map.keySet()){
            System.out.println(key +" :Ksh "+map.get(key));
        }


    }
}