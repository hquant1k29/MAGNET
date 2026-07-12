public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    int[] factorCount =  {
		0, 0, 0, 0
		};
    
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
				
                int[] tempFactorCount = new int[4];
					
                for(int k = 0;
					 k < 4;
					 k++) {
					
                    tempFactorCount[k] = factorCount[k];
						
                
					}
                if(tempFactorCount[0] > 0)  {
					
                    result[j] = 1;
						
                
					} else if(tempFactorCount[1] > 0)  {
					
                    result[j] = 2;
						
                
					} else if(tempFactorCount[2] > 0)  {
					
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