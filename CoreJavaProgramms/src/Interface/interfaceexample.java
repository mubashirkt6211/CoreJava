package Interface;
// If your class has only abstract methods then instead of using class, you can simply use an interface in place of it
// Every method in an interface is public and abstract by default.
// We cannot instantiate an interface.
// Interface only shows the design and it does not provide any implementation.
// To provide an implementation of methods, you need to create a class and instantiate it also.
  public interface interfaceexample {
	 int age=20;
	 String name="Mubashir"; // we can use variable in interface but they are by default final & static
    void msg();
  }
  class Demo implements interfaceexample {

	@Override
	public void msg() {
		// TODO Auto-generated method stub
		System.out.println("here we are defining the code");	
		}
	//we can use another method here
	  public void hello() {
		  System.out.println("Hello");
	} 
	  public static void main(String[] args) {
		  Demo d=new Demo();
		  d.msg();
		  d.hello();
		System.out.println(interfaceexample.name);// we can call interface name.member name becuase its static variable 
	}
  }
// interface just show the design 