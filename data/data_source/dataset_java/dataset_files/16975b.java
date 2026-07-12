public class GPTCloneBench  {

  private static int pow (int x, int n)  {
	
    if (n == 0) return 1;
		
    if (n == 1) return x;
		
    if (n < 0)  {
		
        if (x == 1 || (x == 2 && n == - 1)) return 1;
			
        else return 0;
			
    
		}
    int result = 1;
		
    while (n > 0)  {
		
        if ((n & 1) == 0)  {
			
            x = x * x;
				
            n = n / 2;
				
        
			} else  {
			
            result = result * x;
				
            x = x * x;
				
            n = (n - 1)/2;
				
        
			}
    
		}
    return result;
		

	}


}