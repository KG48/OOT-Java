public class Main {

    public static void main(String[] args) {

        int age = 16;

        if(age < 18) {
            throw new ArithmeticException("Not eligible for voting");
        }

        System.out.println("You can vote");
    }
}