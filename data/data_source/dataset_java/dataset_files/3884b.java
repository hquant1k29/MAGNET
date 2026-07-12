public class GPTCloneBench  {

 public void mouseMoved (MouseEvent e)  {
	
            int x = e.getX ();
		
            int y = e.getY ();
		
            int imgWidth = 35;
		
            int imgHeight = 35;
		
            l5.setBounds (x - (imgWidth / 1.5), y - (imgHeight / 1.5), imgWidth, imgHeight);
		
            l5.repaint ();
		

	}


}