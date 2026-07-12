public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    if(count < charsTiming.size())  {
		
        ((Timer)e.getSource()).setInitialDelay(charsTiming.get(count));
			
        highlightNextWord();
			
    
		}
    else  {
		
        reset();
			
    
		}    if(count < charsTiming.size())  {
		
        ((Timer)e.getSource()).restart();
			
    
		}
    else  {
		
        ((Timer)e.getSource()).stop();
			
    
		}
    count++;
		

	}


}