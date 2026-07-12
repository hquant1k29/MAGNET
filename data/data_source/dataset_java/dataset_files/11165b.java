public class GPTCloneBench  {

 public static boolean isPerfectSquare(long n)  {
	
    for(long i = 0;
		 i * i <= n;
		 i++) {
		
        if(i * i == n) {
			
            return true;
				
        
			}
    
		}
    return false;
		

	}


}