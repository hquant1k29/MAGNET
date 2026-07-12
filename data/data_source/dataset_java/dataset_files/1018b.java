public class GPTCloneBench  {

	public static void main (String [] args)  {
	
    int sayThisManyTimes = 5;
		
    AtomicBoolean saidHello = new AtomicBoolean (false);
		
    MyThread mt = new MyThread (sayThisManyTimes, saidHello);
		
    mt.start ();
		
    while (!saidHello.get ())  {
		
    
		}
    for (int i = 0;
		
    i < sayThisManyTimes;
		 i++)  {
		
    	System.out.println ("Hello ");
			
    	saidHello.set (false);
			
    
		}

	}


}