public class GPTCloneBench  {

 public int[] solution(String S, int[] P, int[] Q)  {
	
        int[] result = new int[P.length];
		
 
        // convert S to char array
        char[] characterInput = S.toCharArray();
		
 
        // map between character and corresponding integer
        int[] characterMapping = new int[256];
		
        for (int i = 0;
		 i < characterInput.length;
		 i++)
             characterMapping[i] = (int) characterInput[i];
		
 
        // loop through P and Q arrays
        for (int i = 0;
		 i < P.length;
		 i++)  {
		
            // set minimum value
            int minValue = 5;
			
            for (int j = P[i];
			 j <= Q[i];
			 j++)  {
			
                int number = characterMapping[S.charAt(j)];
				
                // update minimum value if number is lower
                if (number < minValue)  {
				
                    minValue = number;
					
                
				}
            
			}
            // add minimum value to result
            result[i] = minValue;
			
        
		}
        return result;
		

	}


}