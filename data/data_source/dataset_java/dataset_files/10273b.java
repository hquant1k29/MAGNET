public class GPTCloneBench  {

public Speedo manage (int speed)  {
	
    int lowRange = getLowRange();
		
    int highRange = getHighRange();
		
    return (speed < lowRange) ? onLowTransition() : 
    (speed > highRange) ? onHighTransition() : this;
		 

	}


}