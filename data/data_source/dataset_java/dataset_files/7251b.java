public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    int x = (int) (150 + Math.random () * (getWidth () - 350));
		
    int y = (int) (150 + Math.random () * (getHeight () - 350));
		
    int width = (int) (Math.random () * (getWidth () / 6));
		
    int height = (int) (Math.random () * (getHeight () / 6));
		
    if (x + width > getWidth ())  {
		
        x = getWidth () - width;
			
    
		}
    if (y + height > getHeight ())  {
		
        y = getHeight () - height;
			
    
		}
    float a = (float) (Math.random () * 360);
		
    float b = (float) (Math.random () * 0.5f + 0.5f);
		
    float c = (float) (Math.random () * 0.5f + 0.5f);
		
    Color color = Color.getHSBColor(a, b, c);
		
    lstShapes.add (new MyRectangle (x, y, width, height, color));
		
    repaint ();
		

	}


}