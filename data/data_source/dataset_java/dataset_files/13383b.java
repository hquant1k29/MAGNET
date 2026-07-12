public class GPTCloneBench  {

public Speedo manage (int speed)  {
	
    Speedo result = this;
		    if (speed < getLowRange())  {
		
        result = onLowTransition();
			
    
		}    else if (speed > getHighRange())  {
		
        result = onHighTransition();
			
    
		}    return result;
		

	}


}