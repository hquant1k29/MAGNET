public class GPTCloneBench  {

 public int[] solution(String S, int[] P, int[] Q)  {
	 
int N = S.length();
		
    int M = P.length;
		
    int[] result = new int[M];
		
    int lastA = -1, lastC = -1, lastG = -1;
		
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
				
        
			}
        
        for (int j = 0;
			 j < M;
			 j++)  {
			 
            int startIndex = P[j];
				
            int endIndex = Q[j];
				
            int minimum = 4;
				
            if (startIndex <= lastA && lastA <= endIndex) 
                minimum = 1;
				
            else if (startIndex <= lastC && lastC <= endIndex) 
                minimum = 2;
				
            else if (startIndex <= lastG && lastG <= endIndex) 
                minimum = 3;
				
            result[j] = minimum;
				
        
			}
    
		}
    return result;
		

	}


}