public class GPTCloneBench  {

public void mouseMoved (MouseEvent e)  {
	
    xpos = getX();
		
    polyrot = xpos < 0 ? (polyrot - 1) : (xpos > 0 ? (polyrot + 1) : polyrot);
		
    repaint();
		

	}


}