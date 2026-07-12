public class GPTCloneBench  {

 public void actionPerformed (ActionEvent e)  {
	
    int x = (int) (50 + Math.random () * (getWidth () -150));
		
    int y = (int) (50 + Math.random () * (getHeight () -150));
		
    int width = (int) (Math.random () * (getWidth () / 5));
		
    int height = (int) (Math.random () * (getHeight () / 5));
		
    if (x + width > getWidth ())  {
		
        x = getWidth () - width;
			
    
		}
    if (y + height > getHeight ())  {
		
        y = getHeight () - height;
			
    
		}
    int[] rgb =  {
		(int) (Math.random () * 255), (int) (Math.random () * 255), (int) (Math.random () * 255)
		};
    Color color = Color.getRGB(rgb[0], rgb[1], rgb[2]);
		
    lstShapes.add (new MyRectangle (x, y, width, height, color));
		
    repaint ();
		

	}


}