public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int repeatCount = 5;
		
    AtomicBoolean saidHi = new AtomicBoolean (false);
		
    MyThread myThread = new MyThread (repeatCount, saidHi);
		
    myThread.start ();
		
    for (int i = 0;
		
    i < repeatCount;
		 i ++)  {
		
        while (saidHi.get ())  {
			
        
			}
        System.out.println ("Hi ");
			
        saidHi.set (true);
			
    
		}

	}


}