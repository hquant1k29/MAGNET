public class GPTCloneBench  {

 private static int score (final char [] a, final char [] b, final int idxA, final int idxB)  {
	 
    final int value;
		
    if (idxA >= a.length || idxB >= b.length)  {
		
        value = 0;
			
    
		} else  {
		
        if (a[idxA] == b[idxB])  {
			
            value = 1 + score (a, b, idxA + 1, idxB + 1);
				
        
			} else  {
			
            int x, y;
				
            x = findSubstring(a, b, idxA + 1, idxB);
				
            y = findSubstring(a, b, idxA, idxB + 1);
				            value = Math.max(x, y);
				
        
			}
    
		}
    return(value);
		

	}


}