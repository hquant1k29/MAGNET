public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	
        switch (direction)  {
		
            case UP :
                draw.y--;
			
                break;
			
            case DOWN :
                draw.y++;
			
                break;
			
            case LEFT :
                draw.x--;
			
                break;
			
            case RIGHT :
                draw.x++;
			
                break;
			
            default :
                break;
			
        
		}

	}


}