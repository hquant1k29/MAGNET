public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    int countA = 0;
		
    int countC = 0;
		
    int countG = 0;
		
    int countT = 0;
		
    
    for(int i = 0;
		 i < S.length();
		 i++) {
		
        switch (S.charAt(i))  {
			
            case 'A':
                countA++;
				
                break;
				
            case 'C':
                countC++;
				
                break;
				
            case 'G':
                countG++;
				
                break;
				
            case 'T':
                countT++;
				
                break;
				
        
			}
        for (int j = 0;
			 j < P.length;
			 j++)  {
			
            int start = P[j];
				
            int end = Q[j];
				
            if (i >= start && i <= end)  {
				
                if (countA > 0)  {
					
                    result[j] = 1;
						
                
					} else if (countC > 0)  {
					
                    result[j] = 2;
						
                
					} else if (countG > 0)  {
					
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