public class GPTCloneBench  {

 public int [] solution (String S, int [] P, int [] Q)  {
	
	    char[] chars = S.toCharArray();
		
	    int [] ints = new int[chars.length];
			    int[] result = new int [P.length];
			    // map characters to integers
	    for (int i = 0;
		 i < chars.length;
		 i++)  {
		
		ints[i] = charMapping.get(chars[i]);
			
	    
		}	    // iterate through both P and Q arrays
	    for (int i = 0;
		 i < P.length;
		 i++)  {
		
		// set the initial minimum value 
		int minVal = 5;
			
		for (int j = P[i];
			 j <= Q[i];
			 j++)  {
			
		    if (ints[j] < minVal)  {
				
		        // update the minimum value
		        minVal = ints[j];
					
		    
				}
		
			}
		// add the minimum value to the result
		result[i] = minVal;
			
	    
		}	    return result;
		

	}


}