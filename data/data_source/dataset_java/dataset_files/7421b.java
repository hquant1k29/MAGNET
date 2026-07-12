public class GPTCloneBench  {

 private static int score (final char [] a, final char [] b, final int idxA, final int idxB)  {
	
    final int value;
		
    int currentScore = 0;
		
    if (idxA >= a.length || idxB >= b.length)  {
		
        value = 0;
			
    
		} else  {
		
        if (a[idxA] == b[idxB])  {
			
            currentScore = 1 + score(a, b, idxA + 1, idxB + 1);
				
        
			} else  {
			
            int x, y;
				
            x = score(a, b, idxA + 1, idxB);
				
            y = score(a, b, idxA, idxB + 1);
				            currentScore = Math.max(x, y);
				
        
			}
    
		}
    value = currentScore;
		
    return(value);
		

	}


}