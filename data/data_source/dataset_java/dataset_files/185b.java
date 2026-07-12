public class GPTCloneBench  {

public int [] output (String S, int [] P, int [] Q)  {
	
    final char [] characterArray = S.toCharArray ();
		
    final int [] integerValues = new int [characterArray.length];
		
    for (int index = 0;
		
    index < characterArray.length;
		 index ++)  {
		
        integerValues [index] = characterMapping.get (characterArray [index]);
			
    
		}
    int [] result = new int [P.length];
		
    for (int index = 0;
		
    index < P.length;
		 index ++)  {
		
        if (P [index] == Q [index])  {
			
            result [index] = integerValues [P [index]];
				
            break;
				
        
			}
        final int [] subArray = Arrays.copyOfRange (integerValues, P [index], Q [index] + 1);
			
        final int smallestValue = minimum (subArray);
			
        result [index] = smallestValue;
			
    
		}
    return result;
		

	}


}