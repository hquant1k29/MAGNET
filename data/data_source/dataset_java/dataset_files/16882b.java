public class GPTCloneBench  {

 public int tortoiseMoves ()  {
	
    int positionChange, currentPosition = tGen();
		    if (currentPosition <= 5)  {
		
        positionChange = 3;
			
    
		} 
    else if (currentPosition <= 8)  {
		
        positionChange = 1;
			
    
		} 
    else if (currentPosition == 9 || currentPosition == 10)  {
		
        positionChange = -6;
			
    
		} else  {
		
        positionChange = 0;
			
    
		}
    return currentPosition + positionChange;
		

	}


}