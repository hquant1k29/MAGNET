public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0, flag = 0, temp;
		
    while (N > 0)  {
		
        if ((N & 1) == 1)  {
			
            temp = 0;
				 
            flag = N;
				
        
			} else if (flag != 0)  {
			
            temp++;
				
        
			}
        if (temp > result) result = temp;
			
        N >>= 1;
			
    
		}
    return result;
		

	}


}