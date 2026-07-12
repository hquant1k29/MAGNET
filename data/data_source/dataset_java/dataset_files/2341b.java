public class GPTCloneBench  {

	public static void main (String [] args)  {
	
    int sayThisManyTimes = 5;
		
    AtomicBoolean saidHello = new AtomicBoolean (false);
		
    MyThread mt = new MyThread (sayThisManyTimes, saidHello);
		
    et.start ();
		
    for (int i = 0;
		
    i < sayThisManyTimes;
		 i++)  {
		
        while (saidHello.getAndSet(true))  {
			
        
			}
        System.out.println ("Hello ");
			
        // saidHello.set (true);
			 // Commented out as per updated solution
    
		}

	}


}