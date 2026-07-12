public class GPTCloneBench  {

public void actionPerformed (ActionEvent ae)  {
	
    if (count < wordsTiming.size ())  {
		
        highlightNextChar ();
			
        ((Timer) ae.getSource ()).setInitialDelay (wordsTiming.get (count));
			
        ((Timer) ae.getSource ()).restart ();
			
    
		} else  {
		
        reset ();
			
        ((Timer) ae.getSource ()).stop ();
			
    
		}
    count ++;
		

	}


}