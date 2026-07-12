public class GPTCloneBench  {

public int solution(int N)  {
	
    int result = 0, zeroCount = 0;
		
    for (char bit : Integer.toBinaryString(N).toCharArray())  {
		
        if (bit == '0') zeroCount++;
			
        else  {
			
            result = Math.max(result, zeroCount);
				
            zeroCount = 0;
				
        
			}
    
		}
    return result;
		

	}


}