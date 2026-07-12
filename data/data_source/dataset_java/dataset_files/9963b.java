public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    calculateRandomPosition();
		
    calculateRandomSize();
		
    checkDimensionsAgainstBoundaries();
		
    color = newRandomColor();
		
    lstShapes.add (new MyArc (x, y, width, height, color));
		
    repaint ();
		

	}


}