public class GPTCloneBench  {

public void move (Container container)  {
	
    if (x + deltaX < 0 || x + deltaX > canvasWidth)  {
		
        deltaX = -deltaX;
			
    
		}
    if (y + deltaY < 0 || y + deltaY > canvasHeight)  {
		
        deltaY = -deltaY;
			
    
		}
    x += deltaX;
		
    y += deltaY;
		

	}


}