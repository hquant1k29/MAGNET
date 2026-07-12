public class GPTCloneBench  {

 public static boolean isPrime(int n)  {
	
       if (n == 2)  {
		
           return (n & 1) == 0;
			
       
		}
       if (1 < n && n < 9)  {
		
           return (n & 1) != 0 && n > 1;
			
       
		}
       return isStrongProbablePrime(n, 2) && isStrongProbablePrime(n, 7) && isStrongProbablePrime(n, 61);
		

	}


}