public class GPTCloneBench  {

 public int tortoiseMoves ()  {
	
    int currentPosition = tGen();
		
    if (1 <= currentPosition && currentPosition <= 5)  {
		
        currentPosition += 3;
			
    
		} else if (6 <= currentPosition && currentPosition<= 8)  {
		
        currentPosition += 1;
			
    
		} else if (9 == currentPosition || 10 == currentPosition)  {
		
        currentPosition -= 6;
			
    
		} else  {
		
        currentPosition = 0;
			
    
		}
    return currentPosition;
		

	}


}