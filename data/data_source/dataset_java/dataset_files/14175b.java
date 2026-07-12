public class GPTCloneBench  {

 public static boolean isPrime(int n)  {
	
       if (n == 2)  {
		
           return true;
			
       
		}
       if (n < 9)  {
		
           return (n & 1) != 0 && n > 1;
			
       
		}
       return isStrongProbablePrime(n, 2) && isStrongProbablePrime(n, 7) && isStrongProbablePrime(n, 61);
		

	}


}