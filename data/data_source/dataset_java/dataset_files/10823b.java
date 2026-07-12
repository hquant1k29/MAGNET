public class GPTCloneBench  {

public static int solution(Integer number)  {
	
    int maxGap = 0;
		
    int gapSize = 0;
		
    
    for (char ch : Integer.toBinaryString(number).toCharArray())  {
		
        if (ch == '0')  {
			
            gapSize++;
				
        
			} else  {
			
            maxGap = Math.max(maxGap, gapSize);
				
            gapSize = 0;
				
        
			}
    
		}
    
    return maxGap;
		

	}


}