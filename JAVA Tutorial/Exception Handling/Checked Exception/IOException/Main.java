import java.io.*;

public class Main {

      public static void main(String[] args) {
     
        try {
            FileReader fr = new FileReader("abc.txt");
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}