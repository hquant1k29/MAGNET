public class GPTCloneBench  {

 public void move (Container container)  {
	if (container.xCoor >= canvasWidth || container.xCoor <= 0) {
		
        container.diffX *= -1;
			
   
		}
   if (container.yCoor >= canvasHeight || container.yCoor <= 0) {
		
        container.diffY *= -1;
			
   
		}
   container.xCoor += container.diffX;
		
    container.yCoor += container.diffY;
		

	}


}