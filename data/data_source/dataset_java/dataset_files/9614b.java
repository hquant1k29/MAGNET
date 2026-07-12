public class GPTCloneBench  {

public void solution (int [] integerInput, int [] P, int [] Q, int [] result)  {
	
    for (int index = 0;
		
    index < P.length;
		 index ++)  {
		
        if (P [index] == Q [index])  {
			
            result [index] = integerInput [P [index]];
				
            break;
				
        
			}
        final int [] subArray = Arrays.copyOfRange (integerInput, P [index], Q [index] + 1);
			
        final int minimumValue = minimum (subArray);
			
        result [index] = minimumValue;
			
    
		}

	}


}