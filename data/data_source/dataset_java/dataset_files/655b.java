public class GPTCloneBench  {

public Speedo manage (int speed)  {
	
    if (speed < getLowRange ())  {
		
        return getLowState ();
			
    
		} else if (speed > getHighRange ())  {
		
        return getHighState ();
			
    
		} else  {
		
        return this;
			
    
		}
    onLowTransition ();
		
    onHighTransition ();
		

	}


}