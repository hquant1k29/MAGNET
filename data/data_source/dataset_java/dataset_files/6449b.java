public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0;
		
    int temp;
		
    while (N > 0)  {
		
        N >>= 1;
			
        temp = 0;
			
        while (N > 0 && (N & 1) != 1)  {
			
            temp ++;
				
            N >>= 1;
				
        
			}
        if (temp > result)
            result = temp;
			
    
		}
    return result;
		

	}


}