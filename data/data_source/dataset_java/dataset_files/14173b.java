public class GPTCloneBench  {

 public int solution(int N)  {
	
    Integer result = 0, temp;
		
    while (N > 0)  {
		
        temp = 0;
			
        N = N >> 1;
			
        while ((N & 1) != 1 && N > 0)  {
			
            temp++;
				
            N = N >> 1;
				
        
			}
        result = Math.max(result, temp);
			
    
		}
    return result;
		

	}


}