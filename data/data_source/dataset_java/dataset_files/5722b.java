public class GPTCloneBench  {

public int solution (int N)  {
	
    int result = 0;
		
    int r = 0;
		
    while (N > 0)  {
		
        if ((N & 1) == 1)  {
			
            r = 0;
				
            N>>= 1;
				
            while ((N > 0) && ((N & 1) == 0))  {
				
                r ++;
					
                N>>= 1;
					
            
				}
            result = Math.max (result, r);
				
        
			} else  {
			
            N>>= 1;
				
        
			}
    
		}
    return result;
		

	}


}