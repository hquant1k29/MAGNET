public class GPTCloneBench  {

 public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
		}
    if (n == 0 || n == 1)  {
		
        return true;
			
    
		}
    for (long i = 0;
		 i <= n;
		 i++)  {
		
        if (i * i == n)  {
			
            return true;
				
        
			}
    
		}
    return false;
		

	}


}