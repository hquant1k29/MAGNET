public class GPTCloneBench  {

 public void move (Container container)  {
	if (container.coordinateX >= canvasWidth || container.coordinateX <= 0) {
		
        container.directionX *= -1;
			
   
		}
   if (container.coordinateY >= canvasHeight || container.coordinateY <= 0) {
		
        container.directionY *= -1;
			
   
		}
    container.coordinateX += container.directionX;
		
    container.coordinateY += container.directionY;
		

	}


}