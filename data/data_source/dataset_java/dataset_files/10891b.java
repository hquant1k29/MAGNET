public class GPTCloneBench  {

 
public int[] solution(String S, int[] P, int[] Q) 
     {
	 
        int[] result = new int[P.length];
		 
  
        // map to store the number of each 
        // character of the given string 
        Map<Character, Integer> charToInt =  
            new HashMap<Character, Integer>();
		 
        charToInt.put('A', 1);
		 
        charToInt.put('C', 2);
		 
        charToInt.put('G', 3);
		 
        charToInt.put('T', 4);
		 
  
        // array to store the number of each  
        // character of the given string 
        int[][] factor = new int[S.length()][4];
		 
        int[] temp = new int[4];
		 
  
        // iterating through the string to  
        // store the value of each character 
        for (int i = 0;
		 i < S.length();
		 i++)  {
		 
            int c = charToInt.get(S.charAt(i));
			 
            temp[c - 1]++;
			 
            factor[i][0] = temp[0];
			 
            factor[i][1] = temp[1];
			 
            factor[i][2] = temp[2];
			 
            factor[i][3] = temp[3];
			 
        
		} 
  
        // iterating through the given ranges 
        // and check whether the character is present 
        // or not and store the result in result array 
        for (int i = 0;
		 i < P.length;
		 i++)  {
		 
            int start = P[i];
			 
            int end = Q[i];
			 
            for (int j = 0;
			 j < 4;
			 j++)  {
			 
                if (start == 0)  {
				 
                    if (factor[end][j] != 0)  {
					 
                        result[i] = j + 1;
						 
                        break;
						 
                    
					} 
                
				} 
                else  {
				 
                    if (factor[end][j] -  
                        factor[start - 1][j] > 0)  {
					 
                        result[i] = j + 1;
						 
                        break;
						 
                    
					} 
                
				} 
            
			} 
        
		} 
        return result;
		 

	}


}