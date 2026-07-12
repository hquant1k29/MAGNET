public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    int[] count = new int[4];
		
    for (int i = 0;
		 i < P.length;
		 i++)  {
		 
        int start = P[i];
			
        int end = Q[i];
			
        for (int j = start;
			 j <= end;
			 j++)  {
			
            switch (S.charAt(j))  {
				
                case 'A' :
                    count[0]++;
					
                    break;
					
                case 'C' :
                    count[1]++;
					
                    break;
					
                case 'G' :
                    count[2]++;
					
                    break;
					
                case 'T' :
                    count[3]++;
					
                    break;
					
                default :
                    break;
					
            
				}
        
			}
        if (count[0] > 0)  {
			
            result[i] = 1;
				
        
			} else if (count[1] > 0)  {
			
            result[i] = 2;
				
        
			} else if (count[2] > 0)  {
			
            result[i] = 3;
				
        
			} else  {
			
            result[i] = 4;
				
        
			}
        for (int j = 0;
			 j < 4;
			 j++)  {
			
            count[j] = 0;
				
        
			}
    
		}
    return result;
		

	}


}