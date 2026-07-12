public class GPTCloneBench  {

public Speedo manage (int speed)  {
	
    if (speed < getLowRange())  {
		
        return onLowTransition();
			
    
		} 
    else return speed > getHighRange() ? onHighTransition() : this;
		

	}


}