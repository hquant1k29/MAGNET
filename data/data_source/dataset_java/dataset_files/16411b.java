public class GPTCloneBench  {

boolean isPrime(int number)  {
	
    return IntStream.rangeClosed(2, number/2).noneMatch(i -> number%i == 0);
		

	}


}