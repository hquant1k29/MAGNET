public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    switch (direction)  {
		
        case UP :
            draw.moveY (-1);
			
            break;
			
        case DOWN :
            draw.moveY (1);
			
            break;
			
        case LEFT :
            draw.moveX (-1);
			
            break;
			
        case RIGHT :
            draw.moveX (1);
			
            break;
			
        default :
            break;
			
    
		}

	}


}