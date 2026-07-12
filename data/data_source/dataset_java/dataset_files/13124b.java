public class GPTCloneBench  {

 public static boolean isPerfectSquare(long n)  {
	
    if (n < 0)
        return false;
		    long test = (long) (Math.sqrt(n) + 0.5);
		
    return test * test == n;
		

	}


}