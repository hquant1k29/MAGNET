public class GPTCloneBench  {

public boolean isPrime ()  {
	
      int sqrt = (int) Math.sqrt ((double) value);
		
      int i = 2;
		
      if (sqrt < 2) return true;
		
      do  {
		
        if (value % i == 0) return false;
			
        i++;
			
      
		} while (i <= sqrt);
		
      return true;
		

	}


}