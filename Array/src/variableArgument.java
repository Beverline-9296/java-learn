public class variableArgument {
    public static void main(String[] args){
        //varargs = allow a method to accept a varying number of arguments
         //       make methods more flexible, no need for the overload methods

        // example 1 System.out.println(add(1,2,3,4,5));

        System.out.println(avarage());
    }
    /*
    static int add(int ... numbers){
        int sum =0;
        for (int number: numbers){
            sum+= number;
        }
        return sum;

    }*/

    static double avarage(double... numbers){
        double sum = 0;
        if (numbers.length == 0){
            return 0;
        }
        for (double number: numbers){
            sum += number;
        }
        return sum/numbers.length;
    }
}
