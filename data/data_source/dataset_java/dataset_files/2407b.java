public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int speakThisManyTimes = 5;
		
    AtomicBoolean saidHi = new AtomicBoolean (false);
		
    MyThread th = new MyThread (speakThisManyTimes, saidHi);
		
    th.start ();
		
    for (int i = 0;
		
    i < speakThisManyTimes;
		 i ++)  {
		
        while (saidHi.get ())  {
			
        
			}
        System.out.println ("Hi ");
			
        saidHi.set (true);
			
    
		}

	}


}