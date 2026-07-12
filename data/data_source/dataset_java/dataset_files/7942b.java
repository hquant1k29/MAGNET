public class GPTCloneBench  {

 private static int score (final char [] a, final char [] b, final int idxA, final int idxB)  {
	 
    final int value;
		
    if (idxA >= a.length || idxB >= b.length)  {
		
        value = 0;
			
    
		} else  {
		
        if (a[idxA] == b[idxB])  {
			
            value = 1 + score (a, b, idxA + 1, idxB + 1);
				
        
			} else  {
			
            int x, y, highest;
				
            x = score(a, b, idxA + 1, idxB);
				
            y = score(a, b, idxA, idxB + 1);
				            if(x > y) {
				
                highest = x;
					
            
				}else {
				
                highest = y;
					
            
				}
            value = highest;
				
        
			}
    
		}
    return(value);
		

	}


}