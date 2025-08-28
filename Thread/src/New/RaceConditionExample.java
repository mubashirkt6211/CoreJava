package New;
class Counter
{
	int count;
	public  void increment()
	{
		count++;
	}
}
class RaceConditionExample {
	   public static void main(String[] args) throws InterruptedException{   
	    	
	    	Counter c=new Counter();
	    	
	    	Runnable threadone=()->
	    	{
	    		for(int i=1;i<=10000;i++)
	    		{
	    			c.increment();
	    		}
	    	};
	    	
	    	Runnable threadtwo=()->
	    	{
	    		for(int i=1;i<=10000;i++)
	    		{
	    			c.increment();
	    		}
	    	};
	    	
	    	Thread t1=new Thread(threadone);
	    	Thread t2=new Thread(threadtwo);
	    	 	
	    	t1.start();
	    	t2.start();
	    	
	    	t1.join();
	    	t2.join();
	    	
	    	System.out.println(c.count);
	    }
}



 


    

