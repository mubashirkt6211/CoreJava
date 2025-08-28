package DownCasting;
class Animal {
    public void makeSound() {
        System.out.println("Some generic animal sound");
    }
}

class Dog extends Animal {
    public void makeSound() {
        System.out.println("Bark");
    }
    
    public void fetch() {
        System.out.println("Fetching the ball!");
    }
}

public class Downcasting {
public static void main(String[] args) {
	Animal animal=new Dog();//Upcasting
	
	Dog D=(Dog) animal;//DownCasting
	//
	D.makeSound();
	D.fetch();
}
}
//Down casting is converting a reference of a super class type to a reference of a sub class type
//We can perform Upcasting implicitly or explicitly, but downcasting cannot be implicitly possible.
//To acheive Downcasting we need upcaste first