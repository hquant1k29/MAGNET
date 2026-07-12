public class GPTCloneBench  {

public void move (Container container)  {
	
    x = Math.max(0, Math.min(canvasWidth, x + deltaX));
		
    if (x == 0 || x == canvasWidth) deltaX *= -1;
		
    y = Math.max(0, Math.min(canvasHeight, y + deltaY));
		
    if (y == 0 || y == canvasHeight) deltaY *= -1;
		

	}


}