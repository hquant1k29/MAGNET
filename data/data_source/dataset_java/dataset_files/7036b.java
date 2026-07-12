public class GPTCloneBench  {

public void actionPerformed (ActionEvent ae)  {
	
    Timer source = (Timer) ae.getSource();
		
    int initialDelay = charsTiming.get(count);
		
    if(count < charsTiming.size())  {
		
        highlightNextWord();
			
        source.setInitialDelay(initialDelay);
			
        source.restart();
			
    
		} else  {
		
        reset();
			
        source.stop();
			
    
		}
    count ++;
		

	}


}