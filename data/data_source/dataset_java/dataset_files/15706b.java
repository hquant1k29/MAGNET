public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    int[] factorCount = new int[4];
		
    int factorIndex = 0;
		
    for(int i = 0;
		 i < S.length();
		 i++) {
		
        switch (S.charAt(i))  {
			
            case 'A':
                factorCount[0]++;
				
                break;
				
            case 'C':
                factorCount[1]++;
				
                break;
				
            case 'G':
                factorCount[2]++;
				
                break;
				
            case 'T':
                factorCount[3]++;
				
                break;
				
        
			}
        for (int j = 0;
			 j < P.length;
			 j++)  {
			
            int start = P[j];
				
            int end = Q[j];
				
            if (i >= start && i <= end)  {
				
                if (factorCount[0] > 0)  {
					
                    result[factorIndex] = 1;
						
                
					} else if (factorCount[1] > 0)  {
					
                    result[factorIndex] = 2;
						
                
					} else if (factorCount[2] > 0)  {
					
                    result[factorIndex] = 3;
						
                
					} else  {
					
                    result[factorIndex] = 4;
						
                
					}
                factorIndex++;
					
            
				}
        
			}
    
		}
    return result;
		

	}


}