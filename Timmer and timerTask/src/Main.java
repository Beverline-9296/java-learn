import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {
       //Timer = Class that Schedules tasks at specific tomes or periodically
        //        Useful for :sending notifications,scheduled updates, repetitive action
        // timerTask = Represents the task that will be executed by the timer
        //              you will extend the timertask class to define your work task
        //              create a subclass of timerTask and @override run()

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            int count = 3;
            @Override
            public void run() {
                System.out.println("Hello");
                count --;
                if(count <= 0){
                    System.out.println("Task Complete");
                    timer.cancel();
                }
            }
        };
        timer.schedule(task,0,1000);


    }
}