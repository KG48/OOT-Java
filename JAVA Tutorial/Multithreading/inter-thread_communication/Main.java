
class Shared {

    synchronized void produce() {

        System.out.println("Producer is producing");

        try {

            Thread.sleep(1000);

            System.out.println("Producer completed Work");

            notify();  // Wakes a waiting thread but does not immediately realease the lock

        }
        catch(InterruptedException e) {
            System.out.println(e);
        }
    }

    synchronized void consume() {

        try {

            System.out.println("Consumer is waiting ...");

            wait(); // released the objects monitor lock

            System.out.println("Consumer recieve notification");
        }
        catch(InterruptedException e) {
            System.out.println(e);
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Shared obj = new Shared();

        Thread t1 = new Thread(() -> obj.consume());

        Thread t2 = new Thread(() -> obj.produce());

        t1.start();

        try{
            Thread.sleep(100);
        }
        catch(InterruptedException e) {
            System.out.println(e);
        } 

        t2.start();
    }
}

