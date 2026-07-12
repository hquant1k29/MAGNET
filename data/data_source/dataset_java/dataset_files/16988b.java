public class GPTCloneBench  {

 public int tortoiseMoves()
 {
	
    int moveDistance = 0;
		
    int num = tGen();
		
    if( num >= 1 && num <= 5 )
     {
		
        moveDistance = 3;
			
    
		} 
    else if( num >= 6 && num <= 8 )
     {
		
        moveDistance = 1;
			
    
		}
    else if( num >= 9 && num <= 10 )
     {
		
        moveDistance = -6;
			
    
		}
    
    return moveDistance;
		

	}


}