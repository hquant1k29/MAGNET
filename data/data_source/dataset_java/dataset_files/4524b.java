public class GPTCloneBench  {

    
  public void mouseMoved (MouseEvent e)  {
	
            int x = e.getX ();
		
            int y = e.getY ();
		
            int imgWidth = 100;
		
            int imgHeight = 100;
		
            l5.setBounds (x - (imgWidth / 2), y - (imgHeight / 2), imgWidth, imgHeight);
		
            l5.repaint ();
		

	}


}