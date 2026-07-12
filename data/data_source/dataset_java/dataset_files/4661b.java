public class GPTCloneBench  {

public void actionPerformed (ActionEvent ae)  {
	
    if (val < times.size ())  {
		
        highlightNextWord ();
			
        ((Timer) ae.getSource ()).setInitialDelay (times.get (val));
			
        ((Timer) ae.getSource ()).restart ();
			
    
		} else  {
		
        reset ();
			
        ((Timer) ae.getSource ()).stop ();
			
    
		}
    val ++;
		

	}


}