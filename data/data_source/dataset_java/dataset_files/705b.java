public class GPTCloneBench  {

 public Speedo manage (int speed)  {
	
    if (speed < getLowRange ())  {
		
        onLowTransition ();
			
        return getSpeedoManager ().getLowState ();
			
    
		} else if (speed > getHighRange ())  {
		
        onHighTransition ();
			
        return getSpeedoManager ().getHighState ();
			
    
		} else  {
		
        return this;
			
    
		}

	}


}