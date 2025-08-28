package Constructor;

public class Defaultconstructor {
	int id;  
	String name;  
	//method to display the value of id and name  
	void display(){
		System.out.println(id+" "+name);
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Defaultconstructor d=new Defaultconstructor();
		Defaultconstructor d1=new Defaultconstructor();
		d.display();
		d1.display();

	}

}
//The default constructor is used to provide the default values to the object like 0, null, etc., depending on the type.
//