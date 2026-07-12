public class GPTCloneBench  {

 public void mouseMoved (MouseEvent e)  {
	
    double xpos = (double) e.getX();
		
    if (xpos < 0)  {
		
        polyrot--;
			
    
		} else if (xpos > 0)  {
		
        polyrot++;
			
    
		}
    redraw();
		
    break;
		

	}


}