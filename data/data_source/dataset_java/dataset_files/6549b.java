public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	
        int x = (int) (Math.random () * getWidth ());
		
        int y = (int) (Math.random () * getHeight ());
		
        int radius = (int) (Math.random () * (getWidth () / 4));
		
        if (x + radius > getWidth ())  {
		
            x = getWidth () - radius;
			
        
		}
        Color color = new Color ((int) (Math.random () * 255), (int) (Math.random () * 255), (int) (Math.random () * 255));
		
        lstShapes.add (new MyArc (x, y, radius, color));
		
        repaint ();
		

	}


}