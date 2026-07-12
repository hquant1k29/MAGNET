public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    Timer source = (Timer) e.getSource();
		
    if (count < charsTiming.size())  {
		
        highlightNextWord();
			
        source.setInitialDelay(charsTiming.get(count));
			
        source.restart();
			
    
		} else  {
		
        reset();
			
        source.stop();
			
    
		}
    count++;
		

	}


}