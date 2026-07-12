public class GPTCloneBench  {

 public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
		}
    long low = 0;
		
    long high = n;
		
    while (low <= high)  {
		
        long mid = low + (high - low) / 2;
			
        if (mid*mid == n)  {
			
            return true;
				
        
			}
        else if (mid*mid < n)  {
			
            low = mid + 1;
				
        
			}
        else  {
			
            high = mid - 1;
				
        
			}
    
		}
    return false;
		

	}


}