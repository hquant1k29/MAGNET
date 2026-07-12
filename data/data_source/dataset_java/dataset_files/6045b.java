public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    int x = (int) (Math.random () * getWidth ());
		
    int y = (int) (Math.random () * getHeight ());
		
    int width = (int) (Math.random () * (getWidth () / 4));
		
    int height = (int) (Math.random () * (getHeight () / 4));
		
    if (x + width > getWidth ())  {
		
        x = getWidth () - width;
			
    
		}
    if (x + height > getHeight ())  {
		
        y = getHeight () - height;
			
    
		}
    int red = (int) (Math.random () * 255);
		
    int green = (int) (Math.random () * 255);
		
    int blue = (int) (Math.random () * 255);
		
    Color color = new Color (red, green, blue);
		
    lstShapes.add (new MyRectangle (x, y, width, height, color));
		
    repaint ();
		

	}


}