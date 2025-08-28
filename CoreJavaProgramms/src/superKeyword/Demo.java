package superKeyword;

////Superclass
//class Animal {
// String name;
// // Constructor of superclass
// public Animal(String name) {
//     this.name = name;
// }
// // Method in superclass
// public void sound() {
//     System.out.println("Animal makes a sound");
// }
//}
////Subclass (Child class)
//class Dog extends Animal {
// // Constructor of subclass
// public Dog(String name) {
//     // Call to superclass constructor
//     super(name); // Calls Animal(String name)
// }
// // Overriding the sound() method
// @Override
// public void sound() {
//     // Calling superclass method
//     super.sound();  // Calls Animal's sound()
//     System.out.println("Dog barks");
// }
//}
//public class Demo {
// public static void main(String[] args) {
//     // Creating an object of Dog class
//     Dog dog = new Dog("Lisa");
//     System.out.println("Dog's name: " + dog.name);  // Access superclass field
//     dog.sound();  // Calls overridden method in Dog class
// }
//}
//The super keyword in Java is used to refer to the immediate parent (superclass) of the current object. 
           //It can be used to access:
   //1.Accessing Superclass Methods
   //2.Superclass methods
   //3.Superclass fields
     //Uses of super Keyword:

//1.Accessing Superclass Methods:super.methodName() is used to invoke a method defined in the superclass.
// This can be useful if you want to override a method in a subclass, but still call the superclass version of the method.

//2.Accessing Superclass Constructor:The super() is used to call the constructor of the superclass from the subclass. 
//It must be the first statement in the subclass constructor.

//3.Accessing Superclass Fields:super.fieldName allows access to a field in the superclass when the subclass has a field with the same name



////              Accessing superclass method

//class animal{
//	String name;
//	int age;
//	void sound() {
//		System.out.println("Animal makes sound");
//	}
//	animal(String name,int age){
//		this.name=name;
//		this.age=age;
//	}
//	
//}
//class dog extends animal{
//	String dogbreed;
//	dog(String name, int age,String dogbreed) {
//		super(name, age);
//		this.dogbreed=dogbreed;
//	}
//	void sound() {
//		System.out.println("Dog Bark");
//	}
//	void callsupersound() {
//		super.sound();
//	}
//}
//public class Demo{
//	public static void main(String[] args) {
//		dog d= new dog("Tom",4,"German");
//		d.callsupersound();  //output=Animal makes sound
//		System.out.println(d.name+" "+d.age+" "+d.dogbreed);
//	}
//}


//////   2.Accessing superclass constructor
//class Animal {
//    Animal(String name) {
//        System.out.println("Animal's name is: " + name);
//    }
//}
//
//class Dog extends Animal {
//    Dog(String name) {
//        super(name);  // Calls the constructor of the superclass Animal
//        System.out.println("Dog's name is: " + name);
//    }
//}
//public class Demo{
//	public static void main(String[] args) {
//		 Dog d=new Dog("Tom");
//	}
//}


////////////// 3.Accessing superclass 

class Animal {
    String name = "Animal";
}

class Dog extends Animal {
    String name = "Dog";

    void printNames() {
        System.out.println("Superclass name: " + super.name);  // Refers to Animal's name
        System.out.println("Subclass name: " + this.name);    // Refers to Dog's name
    }
}
public class Demo{
	public static void main(String[] args) {
		Dog d=new Dog();
		d.printNames();
	}
}