public class GPTCloneBench  {

private void updatePosition(int newX, int newY)  {
	
    x = Math.max(newX, 0);
		
    x = Math.min(x, game.getWidth() - 30);
		    y = Math.max(newY, 0);
		
    if (collision())  {
		
        onGround = true;
			
        y = game.ground.getBounds().y - d;
			
    
		}

	}


}