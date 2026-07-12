public class GPTCloneBench  {

public void move(Container container)  {
	
    boolean isWithinXBound = x < canvasWidth && x > 0;
		
    boolean isWithinYBound = y < canvasHeight && y > 0;
		    x += isWithinXBound ? deltaX : - deltaX;
		
    y += isWithinYBound ? deltaY : - deltaY;
		

	}


}