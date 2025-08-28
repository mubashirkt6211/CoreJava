package MarkerInterface;
// Custom Marker Interface
 interface Lockable {
    // No methods, just a marker interface
}

// Class implementing the marker interface
 class Safe implements Lockable {
    // Class body
}

public class Main {
    public static void main(String[] args) {
        Safe safe = new Safe();

        // Check if the object implements the Lockable marker interface
        if (safe instanceof Lockable) {
            System.out.println("This object can be locked.");
        } else {
            System.out.println("This object cannot be locked.");
        }
    }
}
