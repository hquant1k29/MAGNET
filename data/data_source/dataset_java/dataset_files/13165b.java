public class GPTCloneBench  {

public static int solution (Integer number)  {
	
    int trailingZeroes = Integer.numberOfTrailingZeros(number);
		
    number >>>= trailingZeroes;
		
    int currentGap = 0;
		
    int maxGap = 0;
		
    
    while (number > 0)  {
		
        if ((number & 1) == 0)  {
			
            currentGap++;
				
        
			} else  {
			
            maxGap = Math.max(maxGap, currentGap);
				
            currentGap = 0;
				
        
			}
        number >>>= 1;
			
    
		}
    
    return maxGap;
		

	}


}