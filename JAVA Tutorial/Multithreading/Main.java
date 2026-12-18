class MyThread extends Thread {

    public void run() {

        try {
            System.out.println("Thread is running");

            Thread.sleep(1000);

            System.out.println("Thread Execution Completed");
        }

        catch(InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class Main {

    public static void main(String[] args) {

        MyThread t = new MyThread();

        System.out.println("State :- " + t.getState());

        t.start();

        System.out.println("State :- " + t.getState());
    }
}