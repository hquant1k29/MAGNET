public class GPTCloneBench  {

 public void mouseMoved (MouseEvent e)  {
	
            int x = e.getX ();
		
            int y = e.getY ();
		
            int imgWidth = 120;
		
            int imgHeight = 120;
		
            l5.setBounds (x - (imgWidth / 3), y - (imgHeight / 3), imgWidth, imgHeight);
		
            l5.repaint ();
		

	}


}