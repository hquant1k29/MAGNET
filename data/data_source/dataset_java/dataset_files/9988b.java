public class GPTCloneBench  {

boolean isPrime(int x)  {
	
    return x > 2 && IntStream.range(2, x).allMatch(n -> (x % n) != 0);
		

	}


}