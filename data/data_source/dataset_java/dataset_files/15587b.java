public class GPTCloneBench  {

public void run()  {
	
    int next;
		
    synchronized(this)  {
		
        next = sequencer.getAndIncrement();
			
        integers[next-1]++;
			
    
		}

	}


}