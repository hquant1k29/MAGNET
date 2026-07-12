public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	
     int x = (int) (Math.random () * getWidth () - 30);
		
     int y = (int) (Math.random () * getHeight () - 30);
		
     int width = (int) (40 + Math.random () * (getWidth () / 6));
		
     int height = (int) (40 + Math.random () * (getHeight () / 6));
		
     if (x + width > getWidth ())  {
		
         x = getWidth () - width;
			
     
		}
     if (y + height > getHeight ())  {
		
         y = getHeight () - height;
			
     
		}
     int[] rgb =  {
		(int) (Math.random() * 255), (int) (Math.random () * 255), (int) (Math.random () * 255)
		};
     Color color = Color.getHSBColor(rgb[0], rgb[1], rgb[2]);
		
     lstShapes.add (new MyRectangle (x, y, width, height, color));
		
     repaint ();
		

	}


}