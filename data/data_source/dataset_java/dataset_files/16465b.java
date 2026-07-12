public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    if(direction.equals(Direction.UP)) {
		
        draw.incrementY (false);
			
    
		} else if(direction.equals(Direction.DOWN))  {
		
        draw.incrementY (true);
			
    
		} else if(direction.equals(Direction.LEFT))  {
		
        draw.incrementX (false);
			
    
		} else if(direction.equals(Direction.RIGHT))  {
		
        draw.incrementX (true);
			
    
		}

	}


}