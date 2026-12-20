import java.io.*;

public class Main {

    static void readFile() throws IOException {

        FileReader fr = new FileReader("abc.txt");

        System.out.println("File Opened");
    }

    public static void main(String[] args) {

        try{
            readFile();
        }
        catch(IOException e) {
            System.out.println("File not found");
        }
    }
}