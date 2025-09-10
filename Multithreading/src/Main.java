
public class Main {
    public static void main(String[] args) {

        // Multithreading = enable a program to run multiple threads concurrently
        //                   Thread a set of instruction that run independently
        //                   Useful for background task of time-consuming operations


        Thread thread1 = new Thread(new MyRunnable("Beverline"));
        Thread thread2 = new Thread(new MyRunnable("Omondi"));

        System.out.println("GAME START!");
        thread1.start();
        thread2.start();
        try{
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            System.out.println("Main Threat was interrupted");
        }

        System.out.println("GAME OVER!");
    }
}