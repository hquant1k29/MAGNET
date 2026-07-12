public class GPTCloneBench  {

public void actionPerformed(ActionEvent ae)  {
	
    Timer timer = (Timer) ae.getSource();
		
    if(count < charsTiming.size())  {
		
        highlightNextWord();
			
        timer.setInitialDelay(charsTiming.get(count));
			
        timer.restart();
			
    
		}
    else  {
		
        timer.stop();
			
        reset();
			
    
		}
    count++;
		

	}


}