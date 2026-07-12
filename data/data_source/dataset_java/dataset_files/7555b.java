public class GPTCloneBench  {

 public int tortoiseMoves()
 {
	
    int moveDistance;
		
    
    switch (tGen())
     {
		
        case 1:
        case 2:
        case 3:
        case 4:
        case 5:
            moveDistance = 3;
			
            break;
			
            
        case 6:
        case 7:
        case 8:
            moveDistance = 1;
			
            break;
			
            
        case 9:
        case 10:
            moveDistance = -6;
			
            break;
			
            
        default:
            moveDistance = 0;
			
            break;
			
    
		}
    
    return moveDistance;
		

	}


}