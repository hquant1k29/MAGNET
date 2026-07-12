public class GPTCloneBench  {

public void move(Container container)  {
	
    deltaX *= (x <= 0 || x >= canvasWidth) ? -1 : 1;
		
    deltaY *= (y <= 0 || y >= canvasHeight) ? -1 : 1;
		    x += deltaX;
		
    y += deltaY;
		

	}


}