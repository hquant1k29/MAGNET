public class GPTCloneBench  {

public static int solution(Integer number)  {
	
    int maxGap = 0;
		
    int gapCount = -1;
		
    int mask = 1;
		    while (number > 0)  {
		
        if ((number & mask) == 0)  {
			
            if (gapCount >= 0)  {
				
                gapCount++;
					
            
				}
        
			} else  {
			
            maxGap = Math.max(maxGap, gapCount);
				
            gapCount = 0;
				
        
			}
        number>>>=1;
			
    
		}    return maxGap;
		

	}


}