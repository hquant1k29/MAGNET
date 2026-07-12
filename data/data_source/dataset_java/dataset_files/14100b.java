public class GPTCloneBench  {

boolean isPrime(int num)  {
	
    return num > 1 && IntStream.range(2, num).noneMatch(index -> num % index == 0);
		

	}


}