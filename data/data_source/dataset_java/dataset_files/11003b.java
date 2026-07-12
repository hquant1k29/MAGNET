public class GPTCloneBench  {

 public int[] solution(String S, int[] P, int[] Q)  {
	 
int N = S.length();
		
    int M = P.length;
		
    int[] result = new int[M];
		
    int[][] lastOccurrencesMap = new int[3][N];
		
	
	for (int i = 0;
		 i < N;
		 i++)  {
		 
        char c = S.charAt(i);
			
        if (c == 'A')  {
			
            lastOccurrencesMap[0][i] = i;
				
            lastOccurrencesMap[1][i] = lastOccurrencesMap[1][i-1];
				
            lastOccurrencesMap[2][i] = lastOccurrencesMap[2][i-1];
				
        
			} else if (c == 'C')  {
			
            lastOccurrencesMap[1][i] = i;
				
            lastOccurrencesMap[2][i] = lastOccurrencesMap[2][i-1];
				
            lastOccurrencesMap[0][i] = lastOccurrencesMap[0][i-1];
				
        
			} else if (c == 'G')  {
			
            lastOccurrencesMap[2][i] = i;
				
            lastOccurrencesMap[1][i] = lastOccurrencesMap[1][i-1];
				
            lastOccurrencesMap[0][i] = lastOccurrencesMap[0][i-1];
				
        
			}
        else  {
			
            lastOccurrencesMap[2][i] = lastOccurrencesMap[2][i-1];
				
            lastOccurrencesMap[1][i] = lastOccurrencesMap[1][i-1];
				
            lastOccurrencesMap[0][i] = lastOccurrencesMap[0][i-1];
				
        
			}
    
		}
	
	for (int i = 0;
		 i < M;
		 i++)  {
		 
        int startIndex = P[i];
			
        int endIndex = Q[i];
			
        int minimum = 4;
			
        if (lastOccurrencesMap[0][endIndex] >= startIndex) 
            minimum = 1;
			
        else if (lastOccurrencesMap[1][endIndex] >= startIndex) 
            minimum = 2;
			
        else if (lastOccurrencesMap[2][endIndex] >= startIndex) 
            minimum = 3;
			
        result[i] = minimum;
			
    
		}
    return result;
		

	}


}