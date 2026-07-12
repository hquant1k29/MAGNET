public class GPTCloneBench  {

public int[] solution(String S, int[] P, int[] Q)  {
	
    int[] result = new int[P.length];
		
    int[] factor1 = new int[S.length()];
		
    int[] factor2 = new int[S.length()];
		
    int[] factor3 = new int[S.length()];
		
    int[] factor4 = new int[S.length()];
		
    for (int i = 0;
		 i < S.length();
		 i ++)  {
		
        switch (S.charAt(i))  {
			
            case 'A' :
                factor1[i] = 1;
				
                factor2[i] = 0;
				
                factor3[i] = 0;
				
                factor4[i] = 0;
				
                break;
				
            case 'C' :
                factor1[i] = 0;
				
                factor2[i] = 1;
				
                factor3[i] = 0;
				
                factor4[i] = 0;
				
                break;
				
            case 'G' :
                factor1[i] = 0;
				
                factor2[i] = 0;
				
                factor3[i] = 1;
				
                factor4[i] = 0;
				
                break;
				
            case 'T' :
                factor1[i] = 0;
				
                factor2[i] = 0;
				
                factor3[i] = 0;
				
                factor4[i] = 1;
				
                break;
				
            default :
                break;
				
        
			}
    
		}
    for (int i = 0;
		 i < P.length;
		 i ++)  {
		
        int start = P[i];
			
        int end = Q[i];
			
        if(Arrays.stream(factor1, start, end + 1).sum() > 0)  {
			
            result[i] = 1;
				
        
			}
        else if(Arrays.stream(factor2, start, end + 1).sum() > 0)  {
			
            result[i] = 2;
				
        
			}
        else if(Arrays.stream(factor3, start, end + 1).sum() > 0)  {
			
            result[i] = 3;
				
        
			}
        else  {
			
            result[i] = 4;
				
        
			}
    
		}
    return result;
		

	}


}