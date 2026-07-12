public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	
        switch (direction)  {
		
            case UP :
                draw.offsetY(-1);
			
                break;
			
            case DOWN :
                draw.offsetY(1);
			
                break;
			
            case LEFT :
                draw.offsetX(-1);
			
                break;
			
            case RIGHT :
                draw.offsetX(1);
			
                break;
			
            default :
                break;
			
        
		}

	}


}