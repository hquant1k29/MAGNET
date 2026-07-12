public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    if (direction == UP)  {
		
        draw.incrementY(false);
			
    
		}
    else if (direction == DOWN)  {
		
        draw.incrementY(true);
			
    
		}
    else if (direction == LEFT)  {
		
        draw.incrementX(false);
			
    
		}
    else if (direction == RIGHT)  {
		
        draw.incrementX(true);
			
    
		}

	}


}