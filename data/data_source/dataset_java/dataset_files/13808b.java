public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0;
		
    int count = 0;
		
    while (N > 0)  {
		
        N >>= 1;
			
        if ((N & 1) == 0)
            count ++;
			
        else  {
			
            result = Math.max(result, count);
				
            count = 0;
				
        
			}
    
		}
    return result;
		

	}


}