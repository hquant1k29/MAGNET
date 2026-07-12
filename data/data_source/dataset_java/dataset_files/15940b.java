public class GPTCloneBench  {

 public static boolean isPerfectSquare(long n)  {
	
    double sqrt = Math.sqrt(n);
		
    long floor = (long) sqrt;
		
    return (sqrt-floor) == 0;
		

	}


}