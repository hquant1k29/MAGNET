public class GPTCloneBench  {

public void move (Canvas canvas)  {
	
    if (x >= canvas.width || x <= 0)  {
		
        deltaX = - 1 * deltaX;
			
    
		}
    if (y >= canvas.height || y <= 0)  {
		
        deltaY = - 1 * deltaY;
			
    
		}
    x += deltaX;
		
    y += deltaY;
		

	}


}