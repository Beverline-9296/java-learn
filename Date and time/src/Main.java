import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {

        //how to work with date and time
        //(LocalDate,LocalTime,LocalDateTime, UTC timestamp)
        LocalDate date = LocalDate.now();
        System.out.println(date);
        LocalTime time = LocalTime.now();
        System.out.println(time);
        //to retrieve both the date and time
        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println(dateTime);
        //UTC timestamp
        Instant instant = Instant.now();
        System.out.println(instant);

        // Custom format
        LocalDateTime dateTime1 = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-YYYY HH:mm:ss ");
        String newDateTime = dateTime1.format(formatter);
        System.out.println(newDateTime);

        //Custom date
        LocalDateTime dateTime2 = LocalDateTime.of(2025,9,10,10,36,56);
               System.out.println(dateTime2);

        LocalDate date1 = LocalDate.of(2025,9,10);
        System.out.println(date1);
        LocalDate date2 = LocalDate.of(2025,9,10);
        System.out.println(date2);

        //to compare date

        if(date1.isBefore(date2)){
            System.out.println(date1+" is earlier than "+date2);

        }
        else if(date1.isAfter(date2)){
            System.out.println(date1+" is later than "+date2);

        } else if (date1.isEqual(date2)) {
            System.out.println(date1+" is equal to "+date2);
        }
    }
}