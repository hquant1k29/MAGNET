public class GPTCloneBench  {

 public void run()  {
	
    Semaphore saidHello = new Semaphore(0);
		
    for (int i = 0;
		 i < sayThisManyTimes;
		 i++)  {
		
        while (! saidHello.tryAcquire())  {
			 
            System.out.println("Hello");
				
            saidHello.release();
				
        
			}
        System.out.println("World!");
			
    
		}

	}


}