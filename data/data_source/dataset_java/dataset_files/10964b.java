public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    assignXYRandomly();
		
    assignWidthHeightRandomly();
		
    restrictToArea();
		
    color = pickRandomColor();
		
    lstShapes.add (new MyRoundedRectangle (x, y, width, height, color));
		
    repaint ();
		

	}


}