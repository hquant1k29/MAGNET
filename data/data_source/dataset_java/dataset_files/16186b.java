public class GPTCloneBench  {

 public static boolean isPrime(int n)  {
	
       if (n == 2 && (n & 1) == 0)  {
		
           return true;
			
       
		}
       if (1 < n && n < 9 && (n & 1) != 0)  {
		
           return true;
			
       
		}
       return isStrongProbablePrime(n, 2) && isStrongProbablePrime(n, 7) && isStrongProbablePrime(n, 61);
		

	}


}