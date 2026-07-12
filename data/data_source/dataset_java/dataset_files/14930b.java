public class GPTCloneBench  {

 
public int[] solution(String S, int[] P, int[] Q) 
     {
	 
        int[] result = new int[P.length];
		 
  
        // create a 2D array to store the  
        // number of each character 
        int[][] factor = new int[S.length()][4];
		 
  
        // [0]: A, [1]: C, [2]: G, [3]: T 
        int[] factorSum =  {
		0, 0, 0, 0
		}; 
  
        // mapping the symbols and its corresponding integer 
        int[] factorIndice =  {
		1, 2, 3, 4
		}; 
  
        for (int i = 0;
		 i < S.length();
		 i++)  {
		 
            if (S.charAt(i) == 'A') 
                factorSum[0]++;
			 
            else if (S.charAt(i) == 'C') 
                factorSum[1]++;
			 
            else if (S.charAt(i) == 'G') 
                factorSum[2]++;
			 
            else
                factorSum[3]++;
			 
  
            factor[i][0] = factorSum[0];
			 
            factor[i][1] = factorSum[1];
			 
            factor[i][2] = factorSum[2];
			 
            factor[i][3] = factorSum[3];
			 
        
		} 
  
        for (int i = 0;
		 i < P.length;
		 i++)  {
		 
            // calculate the range 
            int start = P[i];
			 
            int end = Q[i];
			 
            int min = 4;
			 
            // if start is 0 
            if (start == 0)  {
			 
                for (int j = 0;
				 j < 4;
				 j++)  {
				 
                    // check the number of character 
                    // at last index 
                    if (factor[end][j] != 0)  {
					 
                        min = factorIndice[j];
						 
                        break;
						 
                    
					} 
                
				} 
                result[i] = min;
				 
            
			} 
            else  {
			 
                // look for index > start and <= end 
                for (int j = 0;
				 j < 4;
				 j++)  {
				 
                    if (factor[end][j] - factor[start - 1][j] > 0)  {
					 
                        min = factorIndice[j];
						 
                        break;
						 
                    
					} 
                
				} 
                result[i] = min;
				 
            
			} 
        
		} 
  
        return result;
		 

	}


}