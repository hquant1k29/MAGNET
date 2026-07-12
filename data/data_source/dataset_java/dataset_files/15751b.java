public class GPTCloneBench  {

public boolean isPrime()  {
	
  int sqrt = (int) Math.sqrt(value);
		
  return !IntStream.rangeClosed(2, sqrt).anyMatch(i -> value % i == 0);
		

	}


}