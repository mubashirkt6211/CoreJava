package LambdaExpression;
interface Hello{
	 void Hi(int a,int b);
}

public class Lambdaexpression {
public static void main(String[] args) {
	Hello h= (a,b) ->//-------------1
			// TODO Auto-generated method stub
			System.out.println("Hi Buddy "+a+" " +b);// when we use only one statement then we remove the curly braces
			h.Hi(5,10);
};
}

// lambda expression in Java is a feature introduced in Java 8 that allows you to express instances of functional interfaces
//(interfaces with a single abstract method) in a more concise and readable way.
// in lambda expression we can pass value, when we pass only one variable then we don't use () in lambda expression-------1
//in interface we pass the data type of the values then we don't mention the data type in lambda expression so we can reduce the line of code 