package ConstructorOverloading;

public class Student {
	    int id;  
	    String name;  
	    int age;
	    //creating two argument constructor  
	    Student(int i,String n){
	    	id=i;
	    	name=n;
	    }
	    void show() {
	    	System.out.println(id+" "+name);
	    }
	    //creating three argument constructor  
	    Student(int i,String n,int a){  
		    id = i;  
		    name = n;  
		    age=a;  
		  }
	    void display()
	    {
	    	System.out.println(id+" "+name+" "+age);
	    	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student(101, "arun");
		Student s1=new Student(102, "ram", 25);
		s.show();
		s1.display();
	}

}
//Constructor overloading in Java is a technique of having more than one constructor with different parameter lists. 
//which is differ in no.of arguments ,order of arguments ,Data type of arguments
//They are arranged in a way that each constructor performs a different task.