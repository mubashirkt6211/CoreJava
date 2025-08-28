
//   we can use this keyword in different senario
//   1.refer the current object instance variable
//   2.invoking current class method
//   3.invoking another constructor of the same class
package thisKeyword;
public class student {
	int rollno;  
	String name;  
	float fee;  
	student(int rollno,String name,float fee){  
	this.rollno=rollno;  
	this.name=name;  
	this.fee=fee;  
	}  
	 student(){          //3
		this(12,"athul",2500);
	}
	void display(){
		System.out.println(rollno+" "+name+" "+fee);
	}  
	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		student s=new student(101, "rahul", 15000);
//		student s1=new student(102, "ram", 20000);
//		s.display();
//		s1.display();
		student obj=new student();
		obj.display();

	}

}
//The this keyword can be used to refer current class instance variable.
//when we canot use this keyword the output will be=0,null,0
//If there's no naming conflict between instance variables and constructor parameters, you don’t necessarily need this.
//Using this is a powerful tool, but it should be used only when necessary to avoid making your constructor overly complex or confusing.
// You can use this() to invoke another constructor in the same class (constructor chaining).

//You’re not invoking another constructor (using this()) if a super() call is already present.