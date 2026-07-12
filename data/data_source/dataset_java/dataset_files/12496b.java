public class GPTCloneBench  {

 public int[] solution(String S, int[] P, int[] Q)  {
	 
    int N = S.length();
		
    int M = P.length;
		
    int[] result = new int[M];
		
    int[] lastOccurrencesMap = new int[3];
		 
    lastOccurrencesMap[0] = -1;
		
    lastOccurrencesMap[1] = -1;
		
    lastOccurrencesMap[2] = -1;
		
    int minimum = 4;
		    for (int i=0;
		 i<N;
		 i++)  {
		
        char c = S.charAt(i);
			
        switch (c)  {
			
            case 'A' :
                lastOccurrencesMap[0] = i;
				
                break;
				
            case 'C' :
                lastOccurrencesMap[1] = i;
				
                break;
				
            case 'G' :
                lastOccurrencesMap[2] = i;
				
                break;
				            default :
                break;
				
        
			}
    
		}    for (int i=0;
		 i<M;
		 i++)  {
		
        int startIndex = P[i];
			
        int endIndex = Q[i];
			        minimum = 4;
			
        if (lastOccurrencesMap[0] >= startIndex && lastOccurrencesMap[0] <= endIndex) {
			
            minimum = 1;
				
        
			}
        else if (lastOccurrencesMap[1] >= startIndex && lastOccurrencesMap[1] <= endIndex) {
			
            minimum = 2;
				
        
			}
        else if (lastOccurrencesMap[2] >= startIndex && lastOccurrencesMap[2] <= endIndex) {
			
            minimum = 3;
				
        
			}        result[i] = minimum;
			
    
		}    return result;
		

	}


}