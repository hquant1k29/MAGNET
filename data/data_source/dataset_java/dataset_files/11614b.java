public class GPTCloneBench  {

public static boolean isPrime (int n)  {
	
   if (n == 2 || n == 3) return true;
		
   if ((n & 1) == 0 || n < 2 || n%3 == 0) return false;
		
   return isStrongProbablePrime (n, 2) && isStrongProbablePrime (n, 7) && isStrongProbablePrime (n, 61);
		

	}


}