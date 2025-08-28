package thisKeyword;
class Person {
    void greet() {
        System.out.println("Hello!");
    }
    
    void callGreet() {
        this.greet();  // Calling the greet method of the current instance
        System.out.println("Hi");
    }
}
public class invokingcurrentclassmethod {
public static void main(String[] args) {
	Person p=new Person();
	p.callGreet();
}
}
