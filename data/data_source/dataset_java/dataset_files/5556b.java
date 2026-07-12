public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	 
    int x = (int) Math.floor (Math.random () * getWidth ());
		
    int y = (int) Math.floor (Math.random () * getHeight ());
		
    int width = (int) Math.floor (Math.random () * (getWidth () / 4));
		
    int height = (int) Math.floor (Math.random () * (getHeight () / 4));
		
    if (x + width > getWidth ())  {
		 
        x = getWidth () - width;
			
    
		}
    if (y + height > getHeight ())  {
		 
        y = getHeight () - height;
			
    
		}
    Color color = new Color ((int) Math.floor (Math.random () * 255), (int) Math.floor (Math.random () * 255), (int) Math.floor (Math.random () * 255));
		
    lstShapes.add (new MyRectangle (x, y, width, height, color));
		 
    repaint ();
		

	}


}