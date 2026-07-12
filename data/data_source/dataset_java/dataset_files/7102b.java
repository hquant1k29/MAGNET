public class GPTCloneBench  {

 public int solution(int N)  {
	
    int maxCount = 0, count = 0;
		
    while (N > 0)  {
		
        if ((N & 1) == 1) {
			
            maxCount = Math.max(maxCount, count);
				
            count = 0;
				
        
			} else
            count++;
			
        N >>= 1;
			
    
		}
    return maxCount;
		

	}


}