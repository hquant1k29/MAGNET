public class GPTCloneBench  {

public void move (Container container)  {
	
    x += deltaX;
		
    y += deltaY;
		
    if (x >= canvasWidth || x <= 0)  {
		
        deltaX *= - 1;
			
        x += deltaX;
			
    
		}
    if (y >= canvasHeight || y <= 0)  {
		
        deltaY *= - 1;
			
        y += deltaY;
			
    
		}

	}


}