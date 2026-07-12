public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    setXandY();
		
    setWidthandHeight();
		
    ensureWithinBounds();
		
    color = createRandomColor();
		
    lstShapes.add (new MySquare (x, y, width, height, color));
		
    repaint ();
		

	}


}