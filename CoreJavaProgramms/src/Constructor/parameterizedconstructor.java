package Constructor;

public class parameterizedconstructor {
	  int id;  
	    String name;  
	    //creating a parameterized constructor  
	    public parameterizedconstructor(int i,String n) {
	       id = i;  
		   name = n; 
		} 
	    //method to display the values  
	    void display(){System.out.println(id+" "+name);} 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		parameterizedconstructor p=new parameterizedconstructor(101, "ayush");//here pass the value
		parameterizedconstructor p1=new parameterizedconstructor(102, "ram");
		p.display();
		p1.display();

	}

}
//The parameterized constructor is used to provide different values to different objects. However, you can provide the same values also.
//It is a special type of method which is used to initialize the object.
//Every time an object is created using the new() keyword, at least one constructor is called.
