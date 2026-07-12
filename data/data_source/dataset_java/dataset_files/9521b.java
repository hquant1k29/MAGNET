public class GPTCloneBench  {

 public void mouseMoved (MouseEvent e)  {
	
    int xpos = (int)e.getX();
		
    if (xpos < 0)  {
		
        polyrot-=1;
			
    
		} else if (xpos > 0)  {
		
        polyrot+=1;
			
    
		}
    postInvalidate();
		
    break;
		

	}


}