public class GPTCloneBench  {

 public void move (Container container)  {
	if (container.getX() >= canvasWidth || container.getX() <= 0) {
		
    container.setDeltaX(container.getDeltaX() * -1);
			
   
		}
   if (container.getY() >= canvasHeight || container.getY() <= 0) {
		
    container.setDeltaY(container.getDeltaY() * -1);
			
   
		}
    container.setX(container.getX() + container.getDeltaX());
		
    container.setY(container.getY() + container.getDeltaY());
		

	}


}