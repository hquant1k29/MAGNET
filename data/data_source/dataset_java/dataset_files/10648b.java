public class GPTCloneBench  {

 public static boolean isPerfectSquare (long n)  {
	
    if (n < 0)  {
		
        return false;
			
    
		} else  {
		
        long root = (long) Math.sqrt(n);
			
        return root * root == n;
			
    
		}

	}


}