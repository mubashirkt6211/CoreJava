package Innerclass;

class Outer {
    private int outerVar = 100;

    class Inner {
        void display() {
            System.out.println("Outer variable: " + outerVar);
        }
    }

    public static void main(String[] args) {
        Outer outer = new Outer();
        // syntax of creating inner class object =outerclassname.innerclassname objectname=outerclassname.new innerclassname()
        Outer.Inner inner = outer.new Inner();  // Create an instance of the inner class.  
        inner.display();  // Output: Outer variable: 100
    }
}



// Non-static inner classes have access to both static and non-static members of the outer class
// Non-static inner classes require an instance of the outer class to be instantiated.
// inner class is a class that is nested within another class. 
//The inner class can access the members (fields, methods) of the outer class, including private members