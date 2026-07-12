public class GPTCloneBench  {

public void actionPerformed(ActionEvent e)  {
	
    Function<Boolean, Void> action;
		
    switch (direction)  {
		
        case UP:
        case DOWN:
            action = draw::incrementY;
			
            break;
			
        case LEFT:
        case RIGHT:
            action = draw::incrementX;
			
            break;
			
        default:
            return;
			
    
		}
    action.apply(direction == DOWN || direction == RIGHT);
		

	}


}