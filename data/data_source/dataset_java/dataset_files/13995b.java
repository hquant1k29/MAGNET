public class GPTCloneBench  {

 public int tortoiseMoves()
 {
	
    int moveDistance;
		
    
    if(tGen() <= 5)
     {
		
        moveDistance = 3;
			
    
		}
    else if(tGen() >= 6 && tGen <= 8)
     {
		
        moveDistance = 1;
			
    
		}
    else if(tGen() >= 9 && tGen() <= 10)
     {
		
        moveDistance = -6;
			
    
		}
    else
     {
		
        moveDistance = 0;
			
    
		}
    
    return moveDistance;
		

	}


}