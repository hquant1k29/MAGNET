public class GPTCloneBench  {

 public static boolean isPerfectSquare(long n)  {
	
    int i = 1;
		
    while(n > 0) {
		
        n -= i;
			
        i += 2;
			
    
		}
    return n == 0;
		

	}


}