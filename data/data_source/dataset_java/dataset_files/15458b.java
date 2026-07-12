public class GPTCloneBench  {

 long pow (long a, int b)  {
	
    if (b == 0) 
        return  1;
		    if (b == 1) 
        return a;
		
    
    long c = 1;
		
    while (b > 0)  {
		
        if (isEven(b))  {
			
            a = a * a;
				
            b = b / 2;
				
        
			}
        else  {
			
            c = c * a;
				
            b--;
				
        
			}
    
		}
    return c;
		

	}


}