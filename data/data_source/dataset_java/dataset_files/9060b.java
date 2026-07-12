public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int sayThisManyTimes = 5;
		
    CountDownLatch latch = new CountDownLatch(1);
		
    MyThread mt = new MyThread (sayThisManyTimes, latch);
		
    mt.start ();
		
    for (int i = 0;
		
    i < sayThisManyTimes;
		 i ++)  {
		
        while (latch.getCount() == 0)  {
			
        
			}
        System.out.println ("Hello ");
			
        latch.countDown();
			
    
		}

	}


}