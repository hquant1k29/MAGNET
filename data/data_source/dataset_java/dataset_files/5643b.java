public class GPTCloneBench  {

public int [] solution (String S, int [] P, int [] Q)  {
	
    final int [] integerInput = new int [S.length()];
		
    for (int counter = 0;
		 counter < S.length();
		 counter ++)  {
		
        integerInput [counter] = characterMapping.get (S.charAt(counter));
			
    
		}
    int [] result = new int [P.length];
		
    for (int index = 0;
		 index < P.length;
		 index ++)  {
		
        if (P [index] == Q [index])  {
			
            result [index] = integerInput [P [index]];
				
        
			} else  {
			
            final int [] subArray = Arrays.copyOfRange (integerInput, P [index], Q [index] + 1);
				
            final int minimumValue = minimum (subArray);
				
            result [index] = minimumValue;
				
        
			}
    
		}
    return result;
		

	}


}