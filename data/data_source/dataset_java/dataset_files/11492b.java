public class GPTCloneBench  {

public static boolean isPrime (int n)  {
	
   if (n < 2) return false;
		
   if ((n & 1) == 0) return n == 2;
		
   else return n < 9 ? n > 1 : isStrongProbablePrime (n, 2) && isStrongProbablePrime (n, 7) && isStrongProbablePrime (n, 61);
		

	}


}