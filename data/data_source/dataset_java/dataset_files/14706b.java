public class GPTCloneBench  {

 long pow (long a, int b)  {
	
    if (b == 0) 
        return 1;
		
    
    long result = a;
		
    int i = b;
		
  
    while (i > 1)  {
		
        result *= a;
			
        --i;
			
    
		}
    return result;
		

	}


}