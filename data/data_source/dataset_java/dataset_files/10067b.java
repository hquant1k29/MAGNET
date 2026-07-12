public class GPTCloneBench  {

 public static boolean isPerfectSquare(long n)  {
	
    if(n < 0) 
        return false;
		
    int i = 0;
		
    while(n > 0) {
		
        n -= (i+i+1);
			
        i++;
			
    
		}
    return n == 0;
		

	}


}