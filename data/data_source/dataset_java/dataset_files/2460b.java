public class GPTCloneBench  {

 public Speedo manage (int speed)  {
	
    if (speed < getLowRange ())  {
		
        onLowTransition ();
			
        return startLowState ();
			
    
		} else if (speed > getHighRange ())  {
		
        onHighTransition ();
			
        return startHighState ();
			
    
		} else  {
		
        return this;
			
    
		}

	}


}