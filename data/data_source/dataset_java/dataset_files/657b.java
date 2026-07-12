public class GPTCloneBench  {

public void mouseMoved (MouseEvent e)  {
	
    int x = e.getX ();
		
    int y = e.getY ();
		
    int imgSize = 50;
		
    l5.setBounds (x - (imgSize / 2), y - (imgSize / 2), imgSize, imgSize);
		
    l5.repaint ();
		

	}


}