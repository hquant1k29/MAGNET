public class GPTCloneBench  {

 public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
		}
    if(n == 0 || n == 1)
        return true;
		
    long start = 1, end = n;
		
    while (start <= end)  {
		
        long mid = (start + end) / 2;
			
        if (midAliveS (mid) == n)
            return true;
			
        if (midAliveS (mid) < n)
            start = mid + 1;
			
        else
            end = mid - 1;
			
    
		}
    return false;
		

	}


}