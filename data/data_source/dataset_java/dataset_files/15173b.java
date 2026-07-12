public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    for (int i = 0;
		 i < P.length;
		 i++)  {
		
        int tempResult;
			
        int start = P[i];
			
        int end = Q[i];
			
        if (S.charAt(start) == 'A')  {
			
            tempResult = 1;
				
        
			} else if (S.charAt(start) == 'C')  {
			
            tempResult = 2;
				
        
			} else if (S.charAt(start) == 'G')  {
			
            tempResult = 3;
				
        
			} else  {
			
            tempResult = 4;
				
        
			}
        while (start < end)  {
			
            if (S.charAt(start) == 'A' && tempResult > 1)  {
				
                tempResult = 1;
					
            
				} else if (S.charAt(start) == 'C' && tempResult > 2)  {
				
                tempResult = 2;
					
            
				} else if (S.charAt(start) == 'G' && tempResult > 3)  {
				
                tempResult = 3;
					
            
				}
            start++;
				
        
			}
        result[i] = tempResult;
			
    
		}
    return result;
		

	}


}