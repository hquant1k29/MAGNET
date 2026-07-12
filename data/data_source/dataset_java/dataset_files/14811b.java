public class GPTCloneBench  {

 public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
		}
    if (n == 0 || n == 1)  {
		
        return true;
			
    
		}
    long left = 0;
		
    long right = n/2;
		
    while (left <= right)  {
		
        long mid = (left + right)/2;
			
        long sq = midPowTwo (mid);
			
        if (sq == n)  {
			
            return true;
				
        
			}
        if (sq < n)  {
			
            left = mid + 1;
				
        
			} else  {
			
            right = mid - 1;
				
        
			}
    
		}
    return false;
		

	}


}