public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0;
		
    int count = 0;
		
    while (N > 0)  {
		
        if ((N & 1) == 1)
            count = 0;
			
        else if (++count > result)
            result = count;
			
        N >>= 1;
			
    
		}
    return result;
		

	}


}