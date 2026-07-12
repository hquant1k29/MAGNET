public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    if(direction.equals("UP")) {
		
        draw.incrementY (false);
			
    
		} else if(direction.equals("DOWN"))  {
		
        draw.incrementY (true);
			
    
		} else if(direction.equals("LEFT"))  {
		
        draw.incrementX (false);
			
    
		} else if(direction.equals("RIGHT"))  {
		
        draw.incrementX (true);
			
    
		}

	}


}