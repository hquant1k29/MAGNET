public class GPTCloneBench  {

public void mouseMoved (MouseEvent e)  {
	
    xpos = getX();
		
    if (xpos != 0)  {
		
        polyrot = xpos > 0 ? ++polyrot : --polyrot;
			
    
		}
    repaint();
		

	}


}