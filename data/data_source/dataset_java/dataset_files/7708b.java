public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0;
		
    while (N != 0)  {
		
        if ((N & 1) == 0)  {
			
            int zeroCount = 0;
				
            while ((N & 1) == 0 && N != 0)  {
				
                zeroCount++;
					
                N >>= 1;
					
            
				}
            result = Math.max(result, zeroCount);
				
        
			}
        N >>= 1;
			
    
		}
    return result;
		

	}


}