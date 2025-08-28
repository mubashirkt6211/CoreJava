package ThreadRaceCondition;



public class Main {
public static void main(String[] args) {
	Task t=new Task();
	ThreadOne t1=new ThreadOne(t);
	ThreadTwo t2=new ThreadTwo(t);
	t1.start();
	t2.start();
}
}




//A race condition in Java (or any concurrent programming environment) occurs when multiple threads or processes try to access and modify shared data at the same time,
//leading to unpredictable or incorrect behavior due to the unsynchronized access. 
//This typically happens when two or more threads attempt to read and write shared data simultaneously without proper synchronization.