public class GPTCloneBench  {

public void move(Container container)  {
	
    if (x >= canvasWidth) 
        deltaX = -deltaX;
		
    if (x <= 0) 
        deltaX = -deltaX;
		
    x += deltaX;
		    if (y >= canvasHeight) 
        deltaY = -deltaY;
		
    if (y <= 0) 
        deltaY = -deltaY;
		
    y += deltaY;
		

	}

}