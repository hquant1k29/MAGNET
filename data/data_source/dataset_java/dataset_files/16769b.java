public class GPTCloneBench  {

 public void move (Container container)  {
	if (container.getPosX() >= canvasWidth || container.getPosX() <= 0) {
		
        container.setDirectionX(container.getDirectionX() * -1);
			
   
		}
   if (container.getPosY() >= canvasHeight || container.getPosY() <= 0) {
		
        container.setDirectionY(container.getDirectionY() * -1);
			
   
		}
    container.setPosX(container.getPosX() + container.getDirectionX());
		
    container.setPosY(container.getPosY() + container.getDirectionY());
		

	}


}