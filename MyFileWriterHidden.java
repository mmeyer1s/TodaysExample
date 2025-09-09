import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class MyFileWriterHidden {
    public static void main(String[] args) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(
                new FileWriter("./TodaysExample.txt"))) {
            bufferedWriter.write("I play golf\nI like coffee\nI am sitting next to Chase Mayer");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
