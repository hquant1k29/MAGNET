public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    if(direction == Direction.UP) {
		
        draw.incrementY (false);
			
    
		} else if(direction == Direction.DOWN)  {
		
        draw.incrementY (true);
			
    
		} else if(direction == Direction.LEFT)  {
		
        draw.incrementX (false);
			
    
		} else if(direction == Direction.RIGHT)  {
		
        draw.incrementX (true);
			
    
		}

	}


}