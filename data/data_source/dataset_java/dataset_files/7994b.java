public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    int factor1Sum = 0;
		
    int factor2Sum = 0;
		
    int factor3Sum = 0;
		
    int factor4Sum = 0;
		
    for (int i = 0;
		 i < S.length();
		 i++)  {
		
        switch (S.charAt(i))  {
			
            case 'A':
                factor1Sum++;
				
                break;
				
            case 'C':
                factor2Sum++;
				
                break;
				
            case 'G':
                factor3Sum++;
				
                break;
				
            case 'T':
                factor4Sum++;
				
                break;
				
            default:
                break;
				
        
			}
        for (int j = 0;
			 j < P.length;
			 j++)  {
			
            int start = P[j];
				
            int end = Q[j];
				
            if(i >= start && i <= end) {
				
                if (factor1Sum > 0)  {
					
                    result[j] = 1;
						
                
					} else if (factor2Sum > 0)  {
					
                    result[j] = 2;
						
                
					} else if (factor3Sum > 0)  {
					
                    result[j] = 3;
						
                
					} else  {
					
                    result[j] = 4;
						
                
					}
            
				}
        
			}
    
		}
    return result;
		

	}


}