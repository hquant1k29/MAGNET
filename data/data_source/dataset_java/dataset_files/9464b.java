public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	
        switch (direction)  {
		
            case UP :
                draw.positionY(draw.getPositionY - 1);
			
                break;
			
            case DOWN :
                draw.positionY(draw.getPositionY + 1);
			
                break;
			
            case LEFT :
                draw.positionX(draw.getPositionX - 1);
			
                break;
			
            case RIGHT :
                draw.positionX(draw.getPositionX + 1);
			
                break;
			
            default :
                break;
			
        
		}

	}


}