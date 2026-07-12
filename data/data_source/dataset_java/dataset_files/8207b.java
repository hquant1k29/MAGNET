public class GPTCloneBench  {

public boolean isPrime ()  {
	
      int sqrt = (int) Math.sqrt ((double) value);
		
      List<Integer> range = IntStream.rangeClosed(2, sqrt).boxed().collect(Collectors.toList());
		
      for (int i : range)  {
		
        if (value % i == 0) return false;
			
      
		}
      return true;
		

	}


}