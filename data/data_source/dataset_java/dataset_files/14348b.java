public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    locateRandomly();
		
    sizeRandomly();
		
    followBoundaries();
		
    color = selectRandomColor();
		
    lstShapes.add (new MyFilledRectangle (x, y, width, height, color));
		
    repaint ();
		

	}


}