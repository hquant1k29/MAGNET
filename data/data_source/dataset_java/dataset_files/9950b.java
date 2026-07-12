public class GPTCloneBench  {

 public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		    char[] characterInput = S.toCharArray();
		
    int[] intInput = new int[characterInput.length];
		    for(int i = 0;
		 i< characterInput.length;
		 i++) {
		
        intInput[i] = charMapping.get(characterInput[i]);
			
    
		}    for (int i = 0;
		 i < P.length;
		 i++)  {
		
        int minValue = 5;
			
        for (int j = P[i];
			 j <= Q[i];
			 j++)  {
			
            int val = intInput[j];
				
            if(val < minValue) minValue = val;
				
        
			}
        result[i] = minValue;
			
    
		}    return result;
		

	}


}