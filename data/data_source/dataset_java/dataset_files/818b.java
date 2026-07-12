public class GPTCloneBench  {

 public Speedo manage (int speed)  {
	
    if (speed < getLowRange ())  {
		
        onLowTransition ();
			
        return lowSpeedStateStack.pop();
			
    
		} else if (speed > getHighRange ())  {
		
        onHighTransition ();
			
        return highSpeedStateStack.pop();
			
    
		} else  {
		
        return this;
			
    
		}

	}


}