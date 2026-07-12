public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int numTimes = 5;
		
    AtomicBoolean alreadySaid = new AtomicBoolean(false);
		
    MyThread myThread = new MyThread(numTimes, alreadySaid);
		
    myThread.start();
		
    for (int i = 0;
		 i < numTimes;
		 i++)  {
		
        while (alreadySaid.get())  {
			
        
			}
        System.out.println("Hi ");
			
        alreadySaid.set(true);
			
    
		}

	}


}