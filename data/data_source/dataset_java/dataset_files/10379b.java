public class GPTCloneBench  {

 long pow (long a, int b)  {
	
    long c = 1;
		
    while (b > 0)  {
		
        if (b & 1) 
            c *= a;
			
        a *= a;
			
        b = b >> 1;
			
    
		}
    return c;
		

	}


}