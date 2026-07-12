public class GPTCloneBench  {

private static int pow(int x, int n)  {
	
    if(n < 0) {
		
        x = 1/x;
			
        n = -n;
			
    
		}
    int pow = 1;
		
    while(n > 0) {
		
        if((n & 1) == 1)
            pow *= x;
			
        x *= x;
			
        n >>= 1;
			
    
		}
    return pow;
		

	}


}