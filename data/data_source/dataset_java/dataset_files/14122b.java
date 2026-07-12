public class GPTCloneBench  {

public Speedo manage (int speed)  {
	
        return (speed < getLowRange ()) ? onLowTransition() : 
        (speed > getHighRange()) ? onHighTransition() : this;
		 

	}


}