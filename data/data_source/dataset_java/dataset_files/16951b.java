public class GPTCloneBench  {

 public static boolean isPrime(int n)  {
	
       boolean ok = (n & 1) != 0;
		
       if (n == 2)  {
		
           return ok;
			
       
		}
       if (n < 9 && n > 1)  {
		
           return ok;
			
       
		}
       return isStrongProbablePrime(n, 2) && isStrongProbablePrime(n, 7) && isStrongProbablePrime(n, 61);
		

	}


}