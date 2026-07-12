public class GPTCloneBench  {

public void run ()  {
	
    int next = sequencer.getAndAdd(1);
		
    synchronized(this)  {
		
        integers[next]++;
			
    
		}

	}


}