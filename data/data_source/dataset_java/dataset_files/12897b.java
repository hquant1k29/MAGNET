public class GPTCloneBench  {

 public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
		}
    if (n == 0 || n == 1)  {
		
        return true;
			
    
		}
    long i = 0;
		
    while (i * i < n)  {
		
        i++;
			
    
		}
    return (i * i == n);
		

	}


}