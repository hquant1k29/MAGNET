public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	if (direction.equalsIgnoreCase("up"))  {
		
	    draw.incrementY(false);
			
	
		} else if (direction.equalsIgnoreCase("down"))  {
		
	    draw.incrementY(true);
			
	
		} else if (direction.equalsIgnoreCase("left"))  {
		
	    draw.incrementX(false);
			
	
		} else if (direction.equalsIgnoreCase("right"))  {
		
	    draw.incrementX(true);
			
	
		}

	}


}