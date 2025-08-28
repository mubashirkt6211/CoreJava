package LambdaExpression;
@FunctionalInterface
interface A
{
	int add(int i, int j);
}
public class LambdaWithReturntype {
	 public static void main(String[] args) {
//	    	
//	   	A obj=new A()
//	   	{
//	   		public int add(int i, int j)
//	   		{
//	   			return i+j;
//	   		}
//	   	};
	    	A obj=(i,j) -> i+j;
	   	
	   	int result=obj.add(10, 4);
	   	System.out.println(result);
	    }
}

//To specify the return type of a lambda expression, you can infer it or explicitly declare it. 
//If it's inferred, Java will automatically determine the return type based on the context in which the lambda expression is used. 
//However, you can also explicitly specify the return type if necessary.

                 //points
//The return type of the lambda expression can be inferred from the target type (i.e., the functional interface).
//If needed, you can explicitly mention the return type in the body of the lambda expression, though this is often not required because Java can infer it.
//The functional interface defines the return type and the parameter types, so the lambda expression must conform to that type.