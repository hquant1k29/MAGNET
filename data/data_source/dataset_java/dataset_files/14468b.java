public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    int x = (int) (Math.random () * getWidth () -60);
		
    int y = (int) (Math.random () * getHeight () -60);
		
    int width = (int) (60 + Math.random () * (getWidth () / 6));
		
    int height = (int) (60 + Math.random () * (getHeight () / 6));
		
    if (x + width > getWidth ())  {
		
        x = getWidth () - width;
			
    
		}
    if (y + height > getHeight ())  {
		
        y = getHeight () - height;
			
    
		}
    float a = (float) (Math.random () * 255);
		
    float b = (float) (Math.random () * 255);
		
    float c = (float) (Math.random () * 255);
		
    Color color = new Color (a, b, c);
		
    lstShapes.add (new MyRectangle (x, y, width, height, color));
		
    repaint ();
		

	}


}