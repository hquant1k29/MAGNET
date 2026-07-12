public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    switch (direction)  {
		
        case UP :
            draw.changeY (false);
			
            break;
			
        case DOWN :
            draw.changeY (true);
			
            break;
			
        case LEFT :
            draw.changeX (false);
			
            break;
			
        case RIGHT :
            draw.changeX (true);
			
            break;
			
        default :
            break;
			
    
		}

	}


}