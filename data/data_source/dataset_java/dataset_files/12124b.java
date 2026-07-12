public class GPTCloneBench  {

 public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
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