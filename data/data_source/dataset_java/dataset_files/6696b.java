public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0;
		
    do  {
		
        if ((N & 1) == 1)  {
			
            int temp = 0;
				
            while ((N >>= 1) > 0 && (N & 1) != 1)  {
				
                temp++;
					
            
				}
            result = result<temp?temp:result;
				
        
			} else  {
			
            N >>= 1;
				
        
			}
    
		} while (N > 0);
		
    return result;
		

	}


}