public class GPTCloneBench  {

public int solution (int N)  {
	
    int result = 0;
		
    while (N > 0)  {
		
        if (N & 1 == 1)  {
			
            int temp = 0;
				
            N>>= 1;
				
            while (N > 0 && (N & 1) != 1)  {
				
                temp++;
					
                N>>= 1;
					
            
				}
            result = Math.max (result, temp);
				 
        
			} else  {
			
            N>>= 1;
				
        
			}
    
		}
    return result;
		

	}


}