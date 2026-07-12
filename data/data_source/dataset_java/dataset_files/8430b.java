public class GPTCloneBench  {

 
// reset within synchronized block
public void run ()  {
	
    synchronized(blinkPane)  {
		
        blinkPane.reset();
			
    
		}

	}


}