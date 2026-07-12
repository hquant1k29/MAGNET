public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    if (direction == UP || direction == DOWN)  {
		
        draw.incrementY(direction == DOWN);
			
    
		}
    else if (direction == LEFT || direction == RIGHT)  {
		
        draw.incrementX(direction == RIGHT);
			
    
		}

	}


}