public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
        switch (direction)  {
		
            case UP :
                draw.increaseHeight();
			
                break;
			
            case DOWN :
                draw.decreaseHeight();
			
                break;
			
            case LEFT :
                draw.decreaseWidth();
			
                break;
			
            case RIGHT :
                draw.increaseWidth();
			
                break;
			
            default :
                break;
			
        
		}

	}


}