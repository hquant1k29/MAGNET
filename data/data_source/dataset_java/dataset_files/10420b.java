public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    setRandomCoordinates();
		
    setRandomDimensions();
		
    enforceBoundaries();
		
    color = getRandomColor();
		
    lstShapes.add (new MyRectangle3D (x, y, width, height, color));
		
    repaint ();
		

	}


}