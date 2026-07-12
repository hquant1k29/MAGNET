public class GPTCloneBench  {

public static int evenDigits (int n)  {
	
    if (n < 0)  {
		
        n = -n;
			
    
		}
    while ((n & 1) == 0 && n)  {
		
        n /= 10;
			
    
		}
    if (n < 10)  {
		
        return n;
			
    
		}
    return n % 10 + evenDigits (n / 10) * 10;
		

	}


}