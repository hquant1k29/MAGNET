public class GPTCloneBench  {

public void move ()  {
	
    x += xa;
		
    y += ya;
		
    x = Math.max(0, Math.min(x, game.getWidth() - 30));
		
    y = (y < 0) ? 0 : (collision() ? game.ground.getBounds().y - d : y);
		

	}


}