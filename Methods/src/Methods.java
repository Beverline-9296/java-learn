public class Methods {
    public static void main(String[] args){
        // methods = a block of code that can be reused when called
        String name = "Beverline";
        int age =43;

    happy(name,age);


    }

    static void happy(String name,int age){
        System.out.println("Happy Birthday to you!");
        System.out.printf("Happy Birthday Dear %s!\n",name);
        System.out.printf("You are %d years old!\n",age);
        System.out.println("Happy Birthday to you\n");

    }
}
