import java.io.*;

public class Read {
    public static void main(String[] args) {

        //how to write a file using java
        //BufferedReaderFileReader = best for reading text files line by line
        //fileInputStream = Best for binary files(eg. images,audio files)
        //RandomAccessFile = best for read/write specific portion of a large file

        String filePath = "read.text";

        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            //System.out.println("File exist");
            //read each line using while loop
            String line;
            while ((line = reader.readLine()) != null){
                System.out.println(line);
            }
        }catch (FileNotFoundException e) {
            System.out.println("Could not locate the file");
        } catch (IOException e) {
            System.out.println("Something went wrong");
        }
    }
}