package Encapsulation;

public class Main {
public static void main(String[] args) {
	BankAccount ba=new BankAccount("Mubashir", 50000);
	 // Access data using getters
    System.out.println("Account Holder: " + ba.getAccountHolderName());
    System.out.println("Balance: $" + ba.getBalance());

    // Modify data using setters
    ba.setBalance(1500);  // Valid balance
    ba.setBalance(-500);  // Invalid balance (negative)

    // Deposit money
    ba.deposit(500);

    // Withdraw money
    ba.withdraw(200);

    // Print final balance
    System.out.println("Final Balance: $" + ba.getBalance());
}
	
}

// encapsulation refers to the bundling of data (fields) and the methods (functions) that operate on the data into a single unit, typically a class. 
//It also involves restricting direct access to some of an object's components and only allowing controlled access via methods, 
//also known as getter and setter methods.
//                              How to Achieve Encapsulation in Java
//To achieve encapsulation, follow these steps:

//Declare the fields (data members) of a class as private: This prevents direct access to the fields from outside the class.
//Provide public getter and setter methods to access and update the value of private fields