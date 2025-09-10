public class Main {
    public static void main(String[] args) {

        //Wrapper classes = allow primitive values (int,char,double,boolean)
        //  Integer                to be used as object."Wrap them in an object"
        //    Double               Generally, don't wrap primitive unless you need an object
        //Character                allow use of collection framework and static utility methods

      /* //Autoboxing
        Integer a =123;
        Double b = 3.4568;
        Character c = '@';
        Boolean d = true;

        //Unboxing
        int x = a;
        double y = b;
        char z = c;
        boolean w = d;
        //convert  integer into string using integer wrapper class
        String a = Integer.toString(123);
        String b = Double.toString(3.4568);
        String c = Character.toString('@');
        String d = Boolean.toString(true);

        String x = a+b+c+d;

        System.out.println(x);

        //to convert string into its preemptive datatype Parse method

        int a = Integer.parseInt("123");
        double b = Double.parseDouble("3.2456");
        char c = "Pizza".charAt(0);
        boolean d = Boolean.parseBoolean("true");

        System.out.println(a);
*/


        char letter = 'b';
        //built in method to check if the character method is a letter or not
        System.out.println(Character.isLetter(letter));
        //check if character is uppercase or not
        System.out.println(Character.isUpperCase(letter));




    }
}