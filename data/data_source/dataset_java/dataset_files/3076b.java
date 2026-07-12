public class GPTCloneBench  {

	public static void main (String [] args)  {
	
    int sayThisManyTimes = 5;
		
    AtomicBoolean saidHello = new AtomicBoolean (false);
		
    MyThread mt = new MyThread (sayThisManyTimes, saidHello);
		
    mt.start ();
		
    for (int i = 0;
		
    i < sayThisManyTimes;
		 i++)  {
		
        if(saidHello.get ())  {
			
        	while (!saidHello.compareAndSet(true, false))  {
				
        	
				}
        
			}
        System.out.println ("Hello ");
			
        saidHello.set (true);
			
    
		}

	}


}