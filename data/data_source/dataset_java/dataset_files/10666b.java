public class GPTCloneBench  {

 public int[] solution (String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    char[] characterInput = S.toCharArray();
		
    int[] integerInput = new int[characterInput.length];
		    for(int index = 0;
		 index < characterInput.length;
		 index++)  {
		
        if (characterInput[index] == 'A') integerInput[index] = 1;
			
        else if (characterInput[index] == 'C') integerInput[index] = 2;
			
        else if (characterInput[index] == 'G') integerInput[index] = 3;
			
        else if (characterInput[index] == 'T') integerInput[index] = 4;
			
    
		}    for (int counter = 0;
		 counter < P.length;
		 counter++)  {
		
        int[] subArray = new int[Q[counter] - P[counter] + 1];
			
        for(int position = P[counter];
			 position <= Q[counter];
			 position++)  {
			
            subArray[position - P[counter]] = integerInput[position];
				
        
			}
        int minimumValue = minimum (subArray);
			
        result[counter] = minimumValue;
			
    
		}    return result;
		

	}


}