public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	
        switch (direction)  {
		
            case UP :
                draw.moveUp();
			
                break;
			
            case DOWN :
                draw.moveDown();
			
                break;
			
            case LEFT :
                draw.moveLeft();
			
                break;
			
            case RIGHT :
                draw.moveRight();
			
                break;
			
            default :
                break;
			
        
		}

	}


}