public class GPTCloneBench  {

 public int [] solution (String S, int [] P, int [] Q)  {
	
    int N = S.length ();
		
    int M = P.length;
		
    int [] result = new int [M];
		
    lastOccurancesArray = new int [3];
		
    for (int i = 0;
		 i < 3;
		 i++)  {
		
        lastOccurancesArray[i] = -1;
			
    
		}
    for (int i = 0;
		 i < N;
		 i++) {
		
        char c = S.charAt(i);
			
        if (c == 'A' || c == 'C' || c == 'G')  {
			
            lastOccurancesArray[c - 'A'] = i;
				 
        
			}
    
		}
    for (int i = 0;
		 i < M;
		 i++)  {
		
        int startIndex = P[i];
			
        int endIndex = Q[i];
			
        int minimum = 4;
			
        for (int n = 0;
			 n < 3;
			 n++)  {
			
            int lastOccurence = lastOccurancesArray[n];
				
            if (lastOccurence != -1 && lastOccurence >= startIndex && lastOccurence <= endIndex)  {
				
                minimum = n + 1;
					
            
				}
        
			}
        result[i] = minimum;
			
    
		}
    return result;
		

	}


}