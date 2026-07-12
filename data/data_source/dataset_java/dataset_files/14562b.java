public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	if (e.getActionCommand().equals("UP"))  {
		 
	    draw.incrementY(false);
			
	
		} else if (e.getActionCommand().equals("DOWN"))  {
		
	    draw.incrementY(true);
			
	
		} else if (e.getActionCommand().equals("LEFT"))  {
		
	    draw.incrementX(false);
			
	
		} else if (e.getActionCommand().equals("RIGHT"))  {
		
	    draw.incrementX(true);
			
	
		}

	}


}