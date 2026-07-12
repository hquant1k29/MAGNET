public class GPTCloneBench  {

public void move (Container container)  {
	
    x = (x + deltaX) >= canvasWidth || (x + deltaX) <= 0 ? x - deltaX : x + deltaX;
		
    y = (y + deltaY) >= canvasHeight || (y + deltaY) <= 0 ? y - deltaY : y + deltaY;
		
    if (x >= canvasWidth || x <= 0) deltaX *= - 1;
		
    if (y >= canvasHeight || y <= 0) deltaY *= - 1;
		

	}


}