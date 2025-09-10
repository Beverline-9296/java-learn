import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Write {
    public static void main(String[] args) {

        //how to write a file using java
        //FileWriter = Good for small or medium-sized text
        //BufferedWriter = better performance for large amount of text
        //PrintWriter = Best for structured data, like reports or log
        //fileOutputStream = Best for binary files(eg. images,audio files)

        String filePath = "test.text";
        // single line of code
        //String textContent = "I love Peanut";
        //multiline of code
        String textContent = """
                heal:
                1.cause (a wound, injury, or person) to become sound or healthy again.
                  "his concern is to heal sick people"
                2.become sound or healthy again.
                  "the bullet wounds had healed"
                3.alleviate (a person's distress or anguish).
                  "time can heal the pain of grief"
                """;
        try(FileWriter writer = new FileWriter(filePath);){
            writer.write(textContent);
            System.out.println("File has been written");
        }catch (FileNotFoundException e){
            System.out.println("Could not locate file location");
        } catch (IOException e) {
            System.out.println("Could not write file");
        }
    }
}