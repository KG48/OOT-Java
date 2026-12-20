import java.util.ArrayList;

public class Main {
    
    public static void main(String[] args) {

        ArrayList<String> names = new ArrayList<>();

        names.add("Karan");
        names.add("Priya");
        names.add("Raj");
        names.add("Karan");

        System.out.println(names);

        System.out.println(names.get(0));

        names.remove("Raj");

        System.out.println(names);
    }
}
