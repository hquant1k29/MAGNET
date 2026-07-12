public class GPTCloneBench  {

  public int[] solution(String S, int[] P, int[] Q)  {
	
        int[] result = new int[P.length];
		        int[] intInput = new int[S.length()];
		
        for (int i = 0;
		 i < S.length();
		 i++)  {
		
            intInput[i] = charMapping.get(S.charAt(i));
			
        
		}        for (int i = 0;
		 i < P.length;
		 i++)  {
		
            int minValue = 5;
			
            for (int j = P[i];
			 j <= Q[i];
			 j++)  {
			
                int inputValue = intInput[j];
				
                if (inputValue < minValue)  {
				
                    minValue = inputValue;
					
                
				}
            
			}
            result[i] = minValue;
			
        
		}        return result;
		

	}


}