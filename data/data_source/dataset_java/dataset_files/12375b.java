public class GPTCloneBench  {

 public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
		}
    if (n == 0 || n == 1)  {
		
        return true;
			
    
		}
    for (long i = 2;
		 i * i < n;
		 i++)  {
		
        if (n % i == 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}