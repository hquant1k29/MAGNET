public class GPTCloneBench  {

public static int solution (int X, int [] A)  {
	
    int [] cnt = new int [X];
		
    int result = -1;
		
    int offset = 0;
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        try  {
			
            cnt [A [i] + offset - 1] ++;
				
            offset ++;
				
        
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