public class GPTCloneBench  {

 
public int [] solution(String S, int[] P, int[] Q)  {
	
    int N = S.length();
		
    int M = P.length;
		
    int[] result = new int[M];
		
    int[][] lastOccurrencesMap = new int[3][N];
		    // Initialise a tracker for each nucleotide
    int lastA = -1;
		
    int lastC = -1;
		
    int lastG = -1;
		
    
    // Track last occurrence of each nucleotide
    for (int i = 0;
		 i < N;
		 i++)  {
		
        char c = S.charAt(i);
			
        if (c == 'A')  {
			
            lastA = i;
				
        
			} else if (c == 'C')  {
			
            lastC = i;
				
        
			} else if (c == 'G')  {
			
            lastG = i;
				
        
			}        // Map position to each nucleotide
        lastOccurrencesMap[0][i] = lastA;
			
        lastOccurrencesMap[1][i] = lastC;
			
        lastOccurrencesMap[2][i] = lastG;
			
    
		}
    // Iterate through all intervals
    for (int i = 0;
		 i < M;
		 i++)  {
		
        int startIndex = P[i];
			
        int endIndex = Q[i];
			        // Find the last occurrence in the interval
        int minimum = 4;
			
        for (int n = 0;
			 n < 3;
			 n++)  {
			
            if (lastOccurrencesMap[n][endIndex] >= startIndex)  {
				
                minimum = n+1;
					
                break;
					
            
				}
        
			}
        result[i] = minimum;
			
    
		}
    return result;
		

	}


}