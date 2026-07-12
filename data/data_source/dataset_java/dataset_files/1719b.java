public class GPTCloneBench  {

public void actionPerformed(ActionEvent ae)  {
	
    if (label <= charsTiming.size())  {
		
        highlightPreviousWord();
			
        ((Timer) ae.getSource()).setInitialDelay(charsTiming.get(label));
			
        ((Timer) ae.getSource()).restart();
			
    
		} else  {
		
        reset();
			
        ((Timer) ae.getSource()).stop();
			
    
		}
    laber++;
		

	}


}