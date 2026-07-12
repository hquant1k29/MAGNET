public class GPTCloneBench  {

	
public static boolean isPrime (int n)  {
	
    return (n & 1) != 0 && (n == 2 || n > 1 && n < 9 || isStrongProbablePrime (n, 2) && isStrongProbablePrime (n, 7) && isStrongProbablePrime (n, 61));
		

	}


}