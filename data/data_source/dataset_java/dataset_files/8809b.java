public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0, count;
		
    while (N != 0)  {
		
        if ((N & 1) == 1)  {
			
            count = result;
				 
            result = 0;
				
        
			} else  {
			
            result++;
				
            count = Math.max(result, count);
				
        
			}
        N >>= 1;
			
    
		}
    return count;
		

	}


}