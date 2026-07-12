public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
        switch (direction)  {
		
            case UP :
                draw.yLocationDecrement();
			
                break;
			
            case DOWN :
                draw.yLocationIncrement();
			
                break;
			
            case LEFT :
                draw.xLocationDecrement();
			
                break;
			
            case RIGHT :
                draw.xLocationIncrement();
			
                break;
			
            default :
                break;
			
        
		}

	}


}