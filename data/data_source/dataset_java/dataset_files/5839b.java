public class GPTCloneBench  {

public Speedo manage (int speed)  {
	
    if (speed < getLowRange())  {
		
        return processLow(speed);
			
    
		} else if (speed > getHighRange())  {
		
        return processHigh(speed);
			
    
		} else  {
		
        return this;
			
    
		}

	}


}