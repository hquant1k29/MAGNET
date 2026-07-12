public class GPTCloneBench  {

public void actionExecuted(ActionEvent ae)  {
	
    if (index < charsTiming.size())  {
		
        showNextCharacter();
			
        ((Timer) ae.getSource()).setInitialDelay(charsTiming.get(index));
			
        ((Timer) ae.getSource()).restart();
			
    
		} else  {
		
        reset();
			
        ((Timer) ae.getSource()).stop();
			
    
		}
    index++;
		

	}


}