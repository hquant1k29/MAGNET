public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int sayThisManyTimes = 5;
		
    boolean saidHello = false;
		
    MyThread mt = new MyThread (sayThisManyTimes, saidHello);
		
    mt.start ();
		
    for (int i = 0;
		
    i < sayThisManyTimes;
		 i ++)  {
		
        synchronized (MyThread.class)  {
			
            while (saidHello)  {
				
            
				}
        System.out.println ("Hello ");
				
        saidHello = true;
				
        
			}
    
		}

	}


}