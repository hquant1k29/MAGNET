public class GPTCloneBench  {

public void mouseMoved (MouseEvent e)  {
	
    xpos = getX();
		 
    switch (xpos < 0 ? -1 : 1)  {
		
      case -1: 
        polyrot--;
			 
        break;
			 
      default: 
        polyrot++;
			 
    
		}
    repaint();
		

	} 


}