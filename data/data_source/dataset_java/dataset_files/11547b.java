public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    Direction directionEnum = Direction.valueOf(direction);
		
    if(directionEnum == Direction.UP) {
		
        draw.incrementY (false);
			
    
		} else if(directionEnum == Direction.DOWN)  {
		
        draw.incrementY (true);
			
    
		} else if(directionEnum == Direction.LEFT)  {
		
        draw.incrementX (false);
			
    
		} else if(directionEnum == Direction.RIGHT)  {
		
        draw.incrementX (true);
			
    
		}

	}


}