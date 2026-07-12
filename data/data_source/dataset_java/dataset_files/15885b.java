public class GPTCloneBench  {

 public Boolean isPrime()  {
	
    if (value == 2) return true;
		    int max = (int) Math.sqrt(value);
		
    for (int counter = 2;
		 counter <= max;
		 counter++)  {
		
        if (value % counter == 0) return false;
			
    
		}
    return true;
	}


}