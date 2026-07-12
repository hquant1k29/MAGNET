public class GPTCloneBench  {

public void actionPerformed (ActionEvent e)  {
	
    int x = (Math.random () * getWidth ()).intValue ();
		
    int y = (Math.random () * getHeight ()).intValue ();
		
    int width = (Math.random () * (getWidth () / 4)).intValue ();
		
    int height = (Math.random () * (getHeight () / 4)).intValue ();
		
    if (x + width > getWidth ())  {
		
        x = getWidth () - width;
			
    
		}
    if (y + height > getHeight ())  {
		
        y = getHeight () - height;
			
    
		}
    Color color = new Color (Math.floor (Math.random () * 255), Math.floor (Math.random () * 255), Math.floor (Math.random () * 255));
		
    lstShapes.add (new MyRectangle (x, y, width, height, color));
		
    repaint ();
		

	}


}