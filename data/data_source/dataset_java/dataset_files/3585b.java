public class GPTCloneBench  {

public void actionPerformed (ActionEvent ae)  {
	
    if (index < charsTiming.length ())  {
		
        highlightNextCharacter ();
			
        ((Timer) ae.getSource ()).setInitialDelay (charsTiming[index]);
			
        ((Timer) ae.getSource ()).restart ();
			
    
		} else  {
		
        reset ();
			
        ((Timer) ae.getSource ()).stop ();
			
    
		}
    index ++;
		

	}


}