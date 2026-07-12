public class GPTCloneBench  {

public void move (Container container)  {
	
    boolean xBorderCrossed = (x + deltaX) >= canvasWidth || (x + deltaX) <= 0;
		
    boolean yBorderCrossed = (y + deltaY) >= canvasHeight || (y + deltaY) <= 0;
		
    x = xBorderCrossed ? x - deltaX : x + deltaX;
		
    y = yBorderCrossed ? y - deltaY : y + deltaY;
		
    if (xBorderCrossed) deltaX *= -1;
		
    if (yBorderCrossed) deltaY *= -1;
		

	}


}