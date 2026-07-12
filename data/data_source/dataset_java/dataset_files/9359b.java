public class GPTCloneBench  {

 public void actionPerformed(ActionEvent e)  {
	
    Timer timer = (Timer) e.getSource();
		
    if(count < charsTiming.size())  {
		
        timer.setInitialDelay(charsTiming.get(count));
			
        highlightNextWord();
			
        timer.restart();
			
    
		}
    else  {
		
        timer.stop();
			
        reset();
			
    
		}
    count++;
		

	}


}