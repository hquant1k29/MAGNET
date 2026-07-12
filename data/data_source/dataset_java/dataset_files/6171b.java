public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
        switch (direction)  {
		
            case UP :
                draw.goUp();
			
                break;
			
            case DOWN :
                draw.goDown();
			
                break;
			
            case LEFT :
                draw.goLeft();
			
                break;
			
            case RIGHT :
                draw.goRight();
			
                break;
			
            default :
                break;
			
        
		}

	}


}