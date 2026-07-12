public class GPTCloneBench  {

 public static boolean isPerfectSquare(long n)  {
	
    long left = 1, right = n;
		
    while (left <= right)  {
		
        long mid = left + (right - left) / 2;
			
        if (mid * mid == n) 
            return true;
			
        if (mid * mid < n)  {
			
            left = mid + 1;
				
        
			} else  {
			
            right = mid - 1;
				
        
			}
    
		}
    return false;
		

	}


}