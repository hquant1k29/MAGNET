public class GPTCloneBench  {

private static int pow (int x, int n)  {
	
    int res = 1;
		
    while(n > 0)  {
		
        if((n & 1) == 1)
            res *= x;
			
        n >>= 1;
			
        x *= x;
			
    
		}
    return res;
		

	}


}