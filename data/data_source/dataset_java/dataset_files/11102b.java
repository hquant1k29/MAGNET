public class GPTCloneBench  {

public void move()  {
	
    x = Math.max(x + xa, 0);
		
    x = Math.min(x, game.getWidth() - 30);
		    y = Math.max(y + ya, 0);
		
    if (collision())  {
		
        onGround = true;
			
        y = game.ground.getBounds().y - d;
			
    
		}

	}


}