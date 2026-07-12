public class GPTCloneBench  {

    public void mouseMoved (MouseEvent e)  {
	
            int x = e.getX ();
		
            int y = e.getY ();
		
            int imgWidth = 140;
		
            int imgHeight = 140;
		
            l5.setBounds (x - (imgWidth / 4), y - (imgHeight / 4), imgWidth, imgHeight);
		
            l5.repaint ();
		

	}


}