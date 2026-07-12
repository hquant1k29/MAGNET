public class GPTCloneBench  {

  public void mouseMoved (MouseEvent e)  {
	
            int x = e.getX ();
		
            int y = e.getY ();
		
            int imgWidth = 75;
		
            int imgHeight = 75;
		
            l5.setBounds (x - (imgWidth / 2.5), y - (imgHeight / 2.5), imgWidth, imgHeight);
		
            l5.repaint ();
		

	}


}