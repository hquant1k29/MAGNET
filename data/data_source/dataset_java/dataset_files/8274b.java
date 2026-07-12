public class GPTCloneBench  {

 public void move (Container container)  {
	if (xLocation >= canvasWidth || xLocation <= 0) {
		
        callX *= -1;
			
   
		}
   if (yLocation >= canvasHeight || yLocation <= 0) {
		
        callY *= -1;
			
   
		}
    xLocation += callX;
		
    yLocation += callY;
		

	}


}