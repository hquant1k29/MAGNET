public class GPTCloneBench  {

 public void move (Container container)  {
	if (xPos >= canvasWidth || xPos <= 0) {
		
        deltaX *= -1;
			
   
		}
   if (yPos >= canvasHeight || yPos <= 0) {
		
        deltaY *= -1;
			
   
		}
   xPos += deltaX;
		
    yPos += deltaY;
		

	}


}