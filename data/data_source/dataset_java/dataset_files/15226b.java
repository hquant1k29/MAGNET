public class GPTCloneBench  {

  long pow (long a, int b)  {
	
    long c = 1;
		
    while (b > 0)  {
		
        if (isEven (b))  {
			
            a *= a;
				
            b /= 2;
				
        
			} else  {
			
            c *= a;
				
            --b;
				
        
			}  
    
		}
    return c;
		

	} 


}