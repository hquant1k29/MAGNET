public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    Int [] cnt = new Int [X];
		 
    Int cntIdx = 0;
		 
    int result = -1;
		 
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        try  {
			
            cnt [cntIdx] = A[i] - 1;
				 
            cntIdx ++;
				 
        
			} catch (ArrayIndexOutOfBoundsException e)  {
			
        
			}
        if (i >= X - 1)  {
			
            for (int j = 0;
				
            j < cnt.length;
				 j ++)  {
				
                if (cnt [j] == 0)  {
					
                    break;
						
                
					}
                if (j == cnt.length - 1)  {
					
                    result = i;
						 
                
					} 
            
				}
        
			}
    
		}
    return result;
		

	}


}