public class GPTCloneBench  {

public static boolean isPerfectSquare(long n) {
	
    if(n<0) return false;
		    Long sqrt = (long) Math.sqrt(n);
		
    return sqrt * sqrt == n;
		

	}


}