public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    loadData();
		
    if (x + width > MAX_WIDTH) x = MAX_WIDTH - width;
		
    if (y + height > MAX_HEIGHT) y = MAX_HEIGHT - height;
		
    generateColor();
		
    lstShapes.add (new MyPolygon (x, y, width, height, color));
		
    repaint ();
		

	}


}