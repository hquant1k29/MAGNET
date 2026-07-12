public class GPTCloneBench  {

public void move(Container container)  {
	
    deltaX = (x <= 0 || x >= canvasWidth) ? -deltaX : deltaX;
		
    deltaY = (y <= 0 || y >= canvasHeight) ? -deltaY : deltaY;
		    x += deltaX;
		
    y += deltaY;
		

	}


}