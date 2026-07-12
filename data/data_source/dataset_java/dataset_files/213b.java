public class GPTCloneBench  {

public void move (Container container)  {
	
    if (positionX >= canvasWidth || positionX <= 0)  {
		
        changeX = - 1 * changeX;
			
    
		}
    if (positionY >= canvasHeight || positionY <= 0)  {
		
        changeY = - 1 * changeY;
			
    
		}
    positionX += changeX;
		
    positionY += changeY;
		

	}


}