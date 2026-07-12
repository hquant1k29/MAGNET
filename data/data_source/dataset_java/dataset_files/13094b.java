public class GPTCloneBench  {

 public int tortoiseMoves()  {
	
    int moveDistance;
		
    int tgenNum = tGen();
		    if(tgenNum > 0 && tgenNum < 6)  {
		
        moveDistance = 3;
			
    
		}
    else if(tgenNum > 5 && tgenNum < 9)  {
		
        moveDistance = 1;
			
    
		}
    else if(tgenNum > 8 && tgenNum < 11)  {
		
        moveDistance = -6;
			
    
		}
    else  {
		
        moveDistance = 0;
			
    
		}    return moveDistance;
		

	}


}