public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    randomlyAssignXY();
		
    randomlyAssignDimensions();
		
    keepWithinFrame();
		
    color = generateRandomRGBColor();
		
    lstShapes.add (new MyEllipse (x, y, width, height, color));
		
    repaint ();
		

	}


}