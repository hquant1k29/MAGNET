public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int sayThisManyTimes = 5;
		
    Boolean saidHello = false;
		
    MyThread mt = new MyThread (sayThisManyTimes, saidHello);
		
    mt.start ();
		
    for (int i = 0;
		
    i < sayThisManyTimes;
		 i ++)  {
		
        while (saidHello)  {
			
        
			}
        System.out.println ("Hello ");
			
        saidHello = true;
			
    
		}

	}


}