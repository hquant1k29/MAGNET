public class GPTCloneBench  {

public static boolean isPrime (int n)  {
	
    if (n == 2)  {
		
        return true;
			
    
		} else if (n == 1 || (n & 1) == 0)  {
		
        return false;
			
    
		} else if (n < 9)  {
		
        return true;
			
    
		} else  {
		
        return isStrongProbablePrime (n, 2) && isStrongProbablePrime (n, 7) && isStrongProbablePrime (n, 61);
			
    
		}

	}


}