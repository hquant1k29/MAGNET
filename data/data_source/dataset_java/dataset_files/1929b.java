public class GPTCloneBench  {

 public static void main (String [] args)  {
	
    int sayThisManyTimes = 5;
		
    ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
		
    MyThread mt = new MyThread (sayThisManyTimes, lock);
		
    mt.start ();
		
    for (int i = 0;
		
    i < sayThisManyTimes;
		 i ++)  {
		
        while (lock.isWriteLocked())  {
			
        
			}
        System.out.println ("Hello ");
			
        lock.writeLock().lock();
			
    
		}

	}


}