public class GPTCloneBench  {

public int [] solution (String S, int [] P, int [] Q)  {
	
    int [] answer = new int [P.length];
		
    
    for (int i = 0;
		 i < P.length;
		 i++)  {
		
        int start = P[i];
			
        int end = Q[i];
			
        String subString = S.substring(start, end + 1);
			
        int minVal = 4;
			 // initialize as biggest nucleotide
        for (int j = 0;
			 j < subString.length();
			 j++)  {
			
            char c = subString.charAt(j);
				
            switch (c)  {
				
                case 'A':
                    minVal = 1;
					
                    break;
					
                case 'C':
                    if (minVal > 2)  {
					
                        minVal = 2;
						
                    
					}
                    break;
					
                case 'G':
                    if (minVal > 3)  {
					
                        minVal = 3;
						
                    
					}
                    break;
					
            
				}
            if (minVal == 1)
                break;
				
        
			}
        answer[i] = minVal;
			
    
		}
    return answer;
		

	}


}