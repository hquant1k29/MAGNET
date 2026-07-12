public class GPTCloneBench  {

public void move(Container container)  {
	
    deltaX = x >= canvasWidth || x <= 0 ? -deltaX : deltaX;
		
    deltaY = y >= canvasHeight || y <= 0 ? -deltaY : deltaY;
		
    x += deltaX == -deltaX ? deltaX : -deltaX;
		
    y += deltaY == -deltaY ? deltaY : -deltaY;
		

	}


}