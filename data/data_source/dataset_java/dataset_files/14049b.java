public class GPTCloneBench  {

public void move (Container container)  {
	
    deltaX = (x + deltaX >= canvasWidth || x + deltaX <= 0) ? -deltaX : deltaX;
		
    deltaY = (y + deltaY >= canvasHeight || y + deltaY <= 0) ? -deltaY : deltaY;
		
    x += deltaX;
		
    y += deltaY;
		

	}


}