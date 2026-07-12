public class GPTCloneBench  {

  public int[] solution(String S, int[] P, int[] Q)  {
	
        char[] characters = S.toCharArray();
		
        int[] ints = new int[characters.length];
		        for (int i = 0;
		 i < characters.length;
		 i++)  {
		
            ints[i] = charMapping.get(characters[i]);
			
        
		}        int[] result = new int[P.length];
		
        for (int i = 0;
		 i < P.length;
		 i++)  {
		
            int minVal = 5;
			
            for (int j = P[i];
			 j <= Q[i];
			 j++)  {
			
                int val = ints[j];
				
                if (val < minVal)  {
				
                    minVal = val;
					
                
				}
            
			}
            result[i] = minVal;
			
        
		}        return result;
		

	}


}