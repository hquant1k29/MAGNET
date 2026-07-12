public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    if (direction == UP)  {
		
        draw.modifyY (false);
			
    
		}
    else if (direction == DOWN)  {
		
        draw.modifyY (true);
			
    
		}
    else if (direction == LEFT)  {
		
        draw.modifyX (false);
			
    
		}
    else if (direction == RIGHT)  {
		
        draw.modifyX (true);
			
    
		}

	}


}