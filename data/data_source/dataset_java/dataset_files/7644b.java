public class GPTCloneBench  {

public void move()  {
	
    xOffset = xa;
		
    yOffset = ya;
		
    if (xOffset < 0)  {
		
        xOffset = 0;
			
    
		} else if (xOffset + 30 > game.getWidth())  {
		
        xOffset = game.getWidth() - 30;
			
    
		}
    if (yOffset < 0)  {
		
        yOffset = 0;
			
    
		} else if (collision())  {
		
        onGround = true;
			
        yOffset = game.ground.getBounds().y - d;
			
    
		}
    x += xOffset;
		
    y += yOffset;
		

	}


}