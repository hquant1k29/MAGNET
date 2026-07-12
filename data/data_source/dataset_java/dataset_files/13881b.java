public class GPTCloneBench  {

public boolean isPrime()  {
	
  int sqrt = (int) Math.sqrt(value);
		
  return IntStream.rangeClosed(2, sqrt).noneMatch(i -> value % i == 0);
		

	}


}