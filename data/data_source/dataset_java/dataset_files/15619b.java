public class GPTCloneBench  {

 public int tortoiseMoves()  {
	
    int currentPosition = tGen();
		
    if (currentPosition  >= 1 && currentPosition  <= 5)  {
		
        currentPosition += 3;
			
    
		} else if (currentPosition  >= 6 && currentPosition <= 8)  {
		
        currentPosition += 1;
			
    
		} else if (currentPosition  == 9 || currentPosition  == 10)  {
		
        currentPosition -= 6;
			
    
		} else  {
		
        currentPosition = 0;
			
    
		}
    return currentPosition;
		

	}


}