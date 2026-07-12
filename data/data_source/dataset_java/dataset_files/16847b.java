public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0;
		
    while (N != 0)  {
		
        N = (N & (~0 << Integer.numberOfTrailingZeros(N)));
			
        result = Math.max(result, Integer.numberOfTrailingZeros(N));
			
        N >>= Integer.numberOfTrailingZeros(N) + 1;
			
    
		}
    return result;
		

	}


}