package ThreadSynchorinazation;



public  class task {
// public synchronized void race1() ---1
// public static synchronized void race1(){
//	 synchronized (this) {
	public synchronized void race1() {
		 for(int i=1;i<=5;i++) {
			 System.out.println(i);
//			 System.out.println("-------------------------------");
		 }
	}
	
// }
// public synchronized void race2()-----1
// public static synchronized  void race2(){
//	 synchronized (this) {
 public synchronized void race2() {
		 for(int i=5;i>=1;i--) {
			 System.out.println(i);
		 }
	}
	
 }
//}
//}
// how to overcome race condition
//1.using synchorinzed keyword
//2.write the task defining code in synchorinzed block this is used to refer the current class object
//3.using static keyword in method body this method use when we create multiple object of a class