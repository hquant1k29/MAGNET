public class GPTCloneBench  {

 public void mouseMoved (MouseEvent e)  {
	
    double xpos = (double)e.getX();
		
    if (xpos < 0)  {
		
        polyrot -=1;
			
    
		} else if (xpos > 0)  {
		
        polyrot +=1;
			
    
		}
    repaint();
		
    return;
		

	}


}