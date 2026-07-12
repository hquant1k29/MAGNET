public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	
        switch (direction)  {
		
            case UP :
                draw.shiftY(-1);
			
                break;
			
            case DOWN :
                draw.shiftY(1);
			
                break;
			
            case LEFT :
                draw.shiftX(-1);
			
                break;
			
            case RIGHT :
                draw.shiftX(1);
			
                break;
			
            default :
                break;
			
        
		}

	}


}