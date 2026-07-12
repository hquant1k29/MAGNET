public class GPTCloneBench  {

public void actionPerformed (ActionEvent ae)  {
	
    if (index < charDelay.size())  {
		
        highLightChangingWord ();
			
        ((Timer) ae.getSource ()).setInitialDelay (charDelay.get (index));
			
        ((Timer) ae.getSource ()).start ();
			
    
		} else  {
		
        reset ();
			
        ((Timer) ae.getSource ()).stop ();
			
    
		}
    index ++;
		

	}


}