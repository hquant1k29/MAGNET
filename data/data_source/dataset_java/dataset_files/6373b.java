public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int sayThisManyTimes = 5;
		
    AtomicReference<Boolean> saidHello = new AtomicReference<Boolean>(false);
		
    MyThread mt = new MyThread (sayThisManyTimes, saidHello);
		
    mt.start ();
		
    for (int i = 0;
		
    i < sayThisManyTimes;
		 i ++)  {
		
        while (!saidHello.compareAndSet (false, true))  {
			
        
			}
        System.out.println ("Hello ");
			
    
		}

	}


}