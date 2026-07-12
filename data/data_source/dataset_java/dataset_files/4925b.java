public class GPTCloneBench  {

 public void mouseMoved(MouseEvent e)  {
	
   int xpos = e.getX();
		
   if (xpos < 0)  {
		
        polyrot--;
			
    
		} else if (xpos > 0)  {
		
        polyrot++;
			
    
		}
    paint();
		
    break;
		

	}


}