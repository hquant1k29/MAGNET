public class GPTCloneBench  {

 public void mouseMoved (MouseEvent e)  {
	
    int xpos = (int) e.getX();
		
    if (xpos < 0)  {
		
        polyrot--;
			
    
		} else if (xpos > 0)  {
		
        polyrot++;
			
    
		}
    invalidate ();
		
    break;
		

	}


}