public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	
        switch (direction)  {
		
            case UP :
                draw.coordinateShift(0,-1);
			
                break;
			
            case DOWN :
                draw.coordinateShift(0,1);
			
                break;
			
            case LEFT :
                draw.coordinateShift(-1,0);
			
                break;
			
            case RIGHT :
                draw.coordinateShift(1,0);
			
                break;
			
            default :
                break;
			
        
		}

	}


}