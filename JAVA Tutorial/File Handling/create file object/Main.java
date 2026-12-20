import java.io.File;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

       try {

        File f = new File("student.txt");

        if(f.createNewFile()) {

            System.out.println("file created Successfully");
        }
        else {

            System.out.println("File alredy Exist");
        }
    }
    catch(IOException e) {

        System.out.println("An error Occured");
    }
    }
}