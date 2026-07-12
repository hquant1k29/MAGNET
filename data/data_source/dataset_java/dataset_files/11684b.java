public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    assignRandomLocation();
		
    assignRandomSize();
		
    applyBoundaryLimits();
		
    color = createColor();
		
    lstShapes.add (new MyLine (x, y, width, height, color));
		
    repaint ();
		

	}


}