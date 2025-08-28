package thread;
class OddEvenPrinter {
    private int limit;
    private int current = 1; // Start from 1 (odd number)
    
    // Constructor to initialize the limit
    public OddEvenPrinter(int limit) {
        this.limit = limit;
    }

    // Method to print odd numbers
    public synchronized void printOdd() {
        while (current <= limit) {
            if (current % 2 != 0) { // Check if the number is odd
                System.out.println("Odd: " + current);
                current++;
                notify(); // Notify the other thread (even) to print
            } else {
                try {
                    wait(); // Wait for the even thread to print
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    // Method to print even numbers
    public synchronized void printEven() {
        while (current <= limit) {
            if (current % 2 == 0) { // Check if the number is even
                System.out.println("Even: " + current);
                current++;
                notify(); // Notify the other thread (odd) to print
            } else {
                try {
                    wait(); // Wait for the odd thread to print
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}

class OddThread implements Runnable {
    private OddEvenPrinter printer;

    // Constructor to pass OddEvenPrinter instance
    public OddThread(OddEvenPrinter printer) {
        this.printer = printer;
    }

    @Override
    public void run() {
        printer.printOdd();
    }
}

class EvenThread implements Runnable {
    private OddEvenPrinter printer;

    // Constructor to pass OddEvenPrinter instance
    public EvenThread(OddEvenPrinter printer) {
        this.printer = printer;
    }

    @Override
    public void run() {
        printer.printEven();
    }
}

public class simple {
    public static void main(String[] args) {
        int limit = 10; // Set the limit to display odd and even numbers
        OddEvenPrinter printer = new OddEvenPrinter(limit);

        // Create two threads: one for odd numbers and one for even numbers
        Thread oddThread = new Thread(new OddThread(printer));
        Thread evenThread = new Thread(new EvenThread(printer));

        // Start both threads
        oddThread.start();
        evenThread.start();
    }
}

