public class GPTCloneBench  {

public Speedo manage (int speed)  {
	
    if (speed < getLowRange())  {
		
        return onLowTransition();
			
    
		}
    else if (speed > getHighRange())  {
		
        return onHighTransition();
			
    
		}    return this;
		

	}


}