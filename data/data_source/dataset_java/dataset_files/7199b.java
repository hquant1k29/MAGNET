public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0;
		
    while (N > 0)  {
		
        if ((N % 2) == 1)  {
			
            int temp = 0;
				
            while (N > 0 && (N % 2) != 1)  {
				
                N /= 2;
					
                temp++;
					
            
				}
            result = Math.max(result, temp);
				
        
			} else  {
			
            N /= 2;
				
        
			}
    
		}
    return result;
		

	}


}