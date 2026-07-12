public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	 
	int x = (int) (Math.random () * getWidth());
		
    int y = (int) (Math.random () * getHeight());
		
    int widthRange = (int) (Math.random () * getWidth() * 0.5);
		
	int widthOffset = (int) (getWidth() - widthRange);
		
    int width = widthOffset + (int) (Math.random () * widthRange);
		
    
    int heightRange = (int) (Math.random () * getHeight() * 0.5);
		
	int heightOffset = (int) (getHeight() - heightRange);
		
    int height = heightOffset + (int) (Math.random () * heightRange);
		
    
    Color color = new Color ((int) (Math.random () * 255), (int) (Math.random () * 255), (int) (Math.random () * 255));
		
    lstShapes.add (new MyRectangle (x, y, width, height, color));
		
    repaint ();
		

	}


}