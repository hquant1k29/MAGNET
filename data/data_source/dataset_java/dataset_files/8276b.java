public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0, temp = 0;
		
    while (N != 0)  {
		
        if ((N & 1) == 0)  {
			
            temp++;
				
            N >>= 1;
				
        
			} else  {
			
            result = Math.max(result, temp);
				
            temp = 0;
				
            N >>= 1;
				
        
			}
    
		}
    return result;
		

	}


}