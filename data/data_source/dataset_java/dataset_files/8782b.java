public class GPTCloneBench  {

  public void actionPerformed (ActionEvent e)  {
	
        int x = (int) (Math.random () * getWidth ());
		
        int y = (int) (Math.random () * getHeight ());
		
        int width = (int) (Math.random () * (getWidth () / 4));
		
        if (x + width > getWidth ())  {
		
            x = getWidth () - width;
			
        
		}
        Color color = new Color ((int) (Math.random () * 255), (int) (Math.random () * 255), (int) (Math.random () * 255));
		
        lstShapes.add (new MyLine (x, y, width, color));
		
        repaint ();
		

	}


}