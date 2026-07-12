public class GPTCloneBench  {

public static int solution(Integer number)  {
	
    int max = 0;
		
    int count = 0;
		    while ((number & 1) == 0)  {
		
        number >>>= 1;
			
    
		}    while (number != 0)  {
		
        if ((number & 1) == 0)  {
			
            count++;
				
        
			} else  {
			
            max = Math.max(max, count);
				
            count = 0;
				
        
			}
        number >>>= 1;
			
    
		}
    return max;
		

	}


}