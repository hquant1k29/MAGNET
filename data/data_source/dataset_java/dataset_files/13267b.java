public class GPTCloneBench  {

private static int pow(int x, int n)  {
	
    int result = 1;
		
    for(;
		 n > 0;
		 n--) {
		
        result *= x;
			
        if (result > Integer.MAX_VALUE)  {
			
            return Integer.MAX_VALUE;
				
        
			}
    
		}
    return result;
		

	}


}