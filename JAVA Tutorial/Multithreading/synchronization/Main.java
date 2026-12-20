package synchronization;

// without synchronization 

class Bank {

    int balance = 1000;

    void withdraw(int amount) {

        if(balance >= amount ) {

            System.out.println(
                Thread.currentThread().getName() + " is withdrawing " + amount
            );
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }
}
public class Main {
    public static void main(String[] args) {

        Bank b = new Bank();

        Thread t1 = new Thread(() -> b.withdraw(700));
        Thread t2 = new Thread(() -> b.withdraw(500));

        t1.start();
        t2.start();
    }
}
