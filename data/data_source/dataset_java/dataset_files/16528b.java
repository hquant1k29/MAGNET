public class GPTCloneBench  {

 public int[] solution(String S, int[] P, int[] Q)  {
	 
    int N = S.length();
		
    int M = P.length;
		
    int[] result = new int[M];
		
    int[][] lastOccurrencesMap = new int[3][N];
		    for(int i = 0;
		 i < N;
		 i++)  {
		
        char c = S.charAt(i);
			
        if(c == 'A')
            lastOccurrencesMap[0][i] = i;
			
        else if(c == 'C')
            lastOccurrencesMap[1][i] = i;
			
        else if(c == 'G')
            lastOccurrencesMap[2][i] = i;
			
    
		}    for(int i=0;
		 i<M;
		 i++)  {
		
        int startIndex = P[i];
			
        int endIndex = Q[i];
			
        int min = 4;
			        if(lastOccurrencesMap[0][endIndex] >= startIndex)  {
			
            min = 1;
				
        
			}
        else if(lastOccurrencesMap[1][endIndex] >= startIndex)  {
			
            min = 2;
				
        
			}
        else if(lastOccurrencesMap[2][endIndex] >= startIndex)  {
			
            min = 3;
				
        
			}
        result[i] = min;
			
    
		}    return result;
		

	}


}