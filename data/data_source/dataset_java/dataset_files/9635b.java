public class GPTCloneBench  {

public static boolean isPrime (int n)  {
	
    if ((n & 1) == 0)  {
		
        if (n == 2)  {
			
            return true;
				
        
			} else  {
			
            return false;
				
        
			}
    
		}
    if (n < 9)  {
		
        if (n > 1)  {
			
            return true;
				
        
			} else  {
			
            return false;
				
        
			}
    
		}
    return isStrongProbablePrime (n, 2) && isStrongProbablePrime (n, 7) && isStrongProbablePrime (n, 61);
		

	}


}