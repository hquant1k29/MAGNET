public class GPTCloneBench  {

 public int[] solution (String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    char[] characterInput = S.toCharArray();
		
    int[] integerInput = new int[characterInput.length];
		    for(int counter = 0;
		 counter < characterInput.length;
		 counter++)  {
		
        if (characterInput[counter] == 'A') integerInput[counter] = 1;
			
        else if (characterInput[counter] == 'C') integerInput[counter] = 2;
			
        else if (characterInput[counter] == 'G') integerInput[counter] = 3;
			
        else if (characterInput[counter] == 'T') integerInput[counter] = 4;
			
    
		}    for (int index = 0;
		 index < P.length;
		 index++)  {
		
        int[] subArray = new int[Q[index] - P[index] + 1];
			
        int i = 0;
			
        int position = P[index];
			
        while(position <= Q[index])  {
			
            subArray[i] = integerInput[position];
				
            i++;
				
            position++;
				
        
			}
        int minimumValue = minimum (subArray);
			
        result[index] = minimumValue;
			
    
		}    return result;
		

	}


}