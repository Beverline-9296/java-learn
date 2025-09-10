public class VariableScope {

    static int x = 3; //CLASS/GLOBAL VARIABLE

    public static void main(String[] args){
        //variable scope = where a variable can be accessed
// varible declared inside a main method is a local varible
        //int x = 1;
        //System.out.println(x);
        doSomething();

    }
    static void doSomething(){

        //int x = 2;//Local
        System.out.println(x);
    }
}
