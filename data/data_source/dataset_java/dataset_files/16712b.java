public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0, zeros = 0;
		
    for (;
		 (N != 0) && ((N & 1) == 0);
		 N >>= 1);
		
    for (;
		 N != 0;
		 N >>= 1)  {
		
        if ((N & 1) == 0)  {
			
            zeros++;
				
        
			} else  {
			
            result = Math.max(result, zeros);
				
            zeros = 0;
				
        
			}
    
		}
    return result;
		

	}


}