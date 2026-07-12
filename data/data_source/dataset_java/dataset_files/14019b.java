public class GPTCloneBench  {

public Speedo manage (int speed)  {
	
    Speedo speedo = this;
		
    if (speed < getLowRange ())  {
		
        speedo = onLowTransition();
			
    
		}
    else if (speed > getHighRange ())  {
		
        speedo = onHighTransition();
			
    
		}
    return speedo;
		

	}


}