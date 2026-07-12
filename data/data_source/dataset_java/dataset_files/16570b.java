public class GPTCloneBench  {

public static int solution(Integer N)  {
	
    String binary = Integer.toBinaryString(N);
		
    int maxLength = 0;
		
    int zeroCount = 0;
		    for(char c : binary.toCharArray())  {
		
        if(c == '0')
            zeroCount++;
			
        else  {
			
            if(zeroCount > maxLength)
                maxLength = zeroCount;
				
            zeroCount = 0;
				
        
			}
    
		}    return maxLength;
		

	}


}