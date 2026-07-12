public class GPTCloneBench  {

public void move (Container container)  {
	
    if (x >= canvasWidth || x <= 0)  {
		
        deltaX = deltaX * -1;
			
    
		}
    if (y >= canvasHeight || y <= 0)  {
		
        deltaY = deltaY * -1;
			
    
		}
    x = x + deltaX;
		
    y = y + deltaY;
		

	}


}