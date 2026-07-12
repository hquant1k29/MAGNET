public class GPTCloneBench  {

public static int solution(Integer number)  {
	
    int maxGap = 0;
		
    int currentGap = 0;
		
    boolean counting = false;
		
    int mask = 1;
		
    
    while (number > 0)  {
		
        if ((number & mask) == 0)  {
			
            if (counting)  {
				
                currentGap++;
					
            
				}
        
			} else  {
			
            counting = true;
				
            maxGap = Math.max(maxGap, currentGap);
				
            currentGap = 0;
				
        
			}
        number >>>= 1;
			
    
		}
    
    return maxGap;
		

	}


}