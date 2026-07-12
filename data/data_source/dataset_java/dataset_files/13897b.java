public class GPTCloneBench  {

public int tortoiseMoves ()  {
	
    int moves = 0;
		
    int tortiseCase = tGen();
		
    if (tortiseCase >= 1 && tortiseCase <= 5)  {
		
        moves = 3;
			
    
		} else if (tortiseCase >= 6 && tortiseCase <= 8)  {
		
        moves = 1;
			
    
		} else if (tortiseCase >= 9 && tortiseCase <= 10)  {
		
        moves = -6;
			
    
		}
    return moves;
		

	}


}