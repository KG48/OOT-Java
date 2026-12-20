import java.util.HashMap;

public class Main {

    public static void main(String[] args) {

        HashMap<Integer, String> Students = new HashMap<>();

        Students.put(101, "Karan");
        Students.put(102, "Rahul");
        Students.put(103, "Amit");
        Students.put(104, "Karan");

        System.out.println(Students);

        System.out.println(Students.get(101));

        Students.remove(102);

        System.out.println(Students);
    }
}