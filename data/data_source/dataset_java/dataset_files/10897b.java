public class GPTCloneBench  {

 public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
		}
    int count = 0;
		
    for (long i = 0;
		 i < n;
		 i++)  {
		
        if (i * i == n && count == 0)  {
			
            count++;
				
            return true;
				
        
			}
    
		}
    return false;
		

	}


}