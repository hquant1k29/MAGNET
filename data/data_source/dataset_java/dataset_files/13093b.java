public class GPTCloneBench  {

 public void move (Container container)  {
	if (container.positionX >= canvasWidth || container.positionX <= 0) {
		
        container.changeX *= -1;
			
   
		}
   if (container.positionY >= canvasHeight || container.positionY <= 0) {
		
        container.changeY *= -1;
			
   
		}
    container.positionX += container.changeX;
		
    container.positionY += container.changeY;
		

	}


}