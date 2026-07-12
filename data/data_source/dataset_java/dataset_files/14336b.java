public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	 
    int xRange = (int) (Math.random () * getWidth () * 0.75);
		
	int xOffset = (int) (Math.random () * (getWidth() - xRange));
		
    int x = xOffset + (int) (Math.random () * xRange);
		
    
    int yRange = (int) (Math.random () * getHeight () * 0.75);
		
	int yOffset = (int) (Math.random () * (getHeight() - yRange));
		
    int y = yOffset + (int) (Math.random () * yRange);
		
   
    int width = (int) (Math.random () * min(xRange, yRange));
		
    int height = (Math.random () * min(xRange, yRange));
		
    
    Color color = new Color ((int) (Math.random () * 255), (int) (Math.random () * 255), (int) (Math.random () * 255));
		
    lstShapes.add (new MyRectangle (x, y, width, height, color));
		
    repaint ();
		

	}


}