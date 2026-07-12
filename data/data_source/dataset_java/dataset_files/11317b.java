public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    if (EnumSet.of(UP, DOWN).contains(direction))  {
		
        draw.incrementY(direction == DOWN);
			
    
		} else if (EnumSet.of(LEFT, RIGHT).contains(direction))  {
		
        draw.incrementX(direction == RIGHT);
			
    
		}

	}


}