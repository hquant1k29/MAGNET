public class GPTCloneBench  {

public void actionPerformed (ActionEvent ae)  {
	
    if (index < delayGaps.size ())  {
		
        highlightNextWord ();
			
        ((Timer) ae.getSource ()).setInitialDelay (delayGaps.get (index));
			
        ((Timer) ae.getSource ()).restart ();
			
    
		} else  {
		
        reset ();
			
        ((Timer) ae.getSource ()).stop ();
			
    
		}
    index ++;
		

	}


}