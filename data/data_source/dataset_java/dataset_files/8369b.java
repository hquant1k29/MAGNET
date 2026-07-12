public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int N = S.length();
		
    int M = P.length;
		
    int[] result = new int[M];
		
    int[][] lastOccurrencesMap = new int[3][N];
		
    int lastA = -1;
		
    int lastC = -1;
		
    int lastG = -1;
		
    for (int i = 0;
		 i < N;
		 i++)  {
		
        switch (S.charAt(i))  {
			
            case 'A':
                lastA = i;
				
                break;
				
            case 'C':
                lastC = i;
				
                break;
				
            case 'G':
                lastG = i;
				
                break;
				
        
			}
        lastOccurrencesMap[0][i] = lastA;
			
        lastOccurrencesMap[1][i] = lastC;
			
        lastOccurrencesMap[2][i] = lastG;
			
    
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
			
            int lastOccurrence = getLastNucleotideOccurrence(startIndex, endIndex, n);
				
            if (lastOccurrence != -1)  {
				
                minimum = n + 1;
					
                break;
					
            
				}
        
			}
        result[i] = minimum;
			
    
		}
    return result;
		

	}


}