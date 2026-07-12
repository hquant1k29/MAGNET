public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	if (direction == "up" )  {
		
    draw.incrementY(false);
			
    
		} else if (direction == "down")  {
		
    draw.incrementY(true);
			
    
		} else if (direction == "left")  {
		
    draw.incrementX(false);
			
    
		} else if (direction == "right")  {
		
    draw.incrementX(true);
			
    
		}

	}


}