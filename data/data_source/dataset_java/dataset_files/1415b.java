public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int sayThisManyTimes = 5;
		
    AtomicBoolean saidHello = new AtomicBoolean (false);
		
    MyThread mt = new MyThread (sayThisManyTimes - 1, saidHello);
		
    mt.start ();
		
    for (int i = 0;
		
    i < sayThisManyTimes + 1;
		 i ++)  {
		
        while (saidHello.get ())  {
			
        
			}
        System.out.println ("Hello ");
			
        saidHello.set (true);
			
    
		}

	}


}