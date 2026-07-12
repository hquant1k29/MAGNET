public class GPTCloneBench  {

 public int tortoiseMoves() 
 {
	
    int moveDistance = 0;
		
    if(tGen() == 1 || tGen() == 2 || tGen() == 3 || tGen() == 4 || tGen() == 5) 
     {
		
        moveDistance = 3;
			
    
		}
    
    else if(tGen() == 6 || tGen() == 7 || tGen() == 8)
     {
		
        moveDistance = 1;
			
    
		}
    
    else if(tGen() == 9 || tGen() == 10) 
     {
		
        moveDistance = -6;
			
    
		}
    
    
    return moveDistance;
		

	}


}