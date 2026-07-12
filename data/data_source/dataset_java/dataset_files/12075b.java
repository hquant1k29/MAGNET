public class GPTCloneBench  {

private static int pow(int x, int n)  {
	
    int res = 1;
		
    while (n-- != 0)  {
		
        res *= x;
			
        if (res > Integer.MAX_VALUE)  {
			
            return Integer.MAX_VALUE;
				
        
			}
    
		}
    return res;
		

	}


}