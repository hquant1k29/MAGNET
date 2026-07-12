public class GPTCloneBench  {

public void actionPerformed (ActionEvent ae)  {
	
    if (counter < wordTiming.length ())  {
		
        lightHighlightWord ();
			
        ((Timer) ae.getSource ()).setInitialDelay (wordTiming.get (counter));
			
        ((Timer) ae.getSource ()).restart ();
			
    
		} else  {
		
        reset ();
			
        ((Timer) ae.getSource ()).stop ();
			
    
		}
    counter ++;
		

	}


}