public class GPTCloneBench  {

public int [] solution (String S, int [] P, int [] Q)  {
	
    char [] c = S.toCharArray();
		
    int [] input = new int[c.length];
		
    for (int i = 0;
		 i < c.length;
		 ++i) 
        input[i] = characterMapping.get(c[i]);
		    int [] result = new int [P.length];
		
    for (int i = 0;
		 i < P.length;
		 ++i)  {
		
        if (P[i] == Q[i])  {
			
            result[i] = input[P[i]];
				
            break;
				
        
			}
        int [] subArray = Arrays.copyOfRange(input, P[i], Q[i]+1);
			
        int minVal = minimum(subArray);
			
        result[i] = minVal;
			
    
		}
    return result;
		

	}


}