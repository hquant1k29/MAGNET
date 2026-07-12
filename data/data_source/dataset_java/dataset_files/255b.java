public class GPTCloneBench  {

public static void main(String[] args)  {
	
    int howManyTimes = 5;
		
    AtomicBoolean isSaid = new AtomicBoolean(false);
		
    MyThread myt = new MyThread(howManyTimes, isSaid);
		
    myt.start();
		
    for (int i = 0;
		 i < howManyTimes;
		 i++)  {
		
        while (isSaid.get())  {
			
        
			}
        System.out.println("Hey ");
			
        isSaid.set(true);
			
    
		}

	}


}