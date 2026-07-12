public class GPTCloneBench  {

  public int[] solution(String S, int[] P, int[] Q)  {
	
        int[] result = new int[P.length];
		        char[] inputCharacters = S.toCharArray();
		
        int[] charToIntMapping = new int[256];
		        for (int i = 0;
		 i < 256;
		 i++)  {
		
            charToIntMapping[i] = (int) inputCharacters[i];
			
        
		}        for (int i = 0;
		 i < P.length;
		 i++)  {
		
            int minIntValue = 5;
			
            for (int j = P[i];
			 j <= Q[i];
			 j++)  {
			
                int intValue = charToIntMapping[S.charAt(j)];
				
                if (intValue < minIntValue)  {
				
                    minIntValue = intValue;
					
                
				}
            
			}
            result[i] = minIntValue;
			
        
		}
        return result;
		

	}


}