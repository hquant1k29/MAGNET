public class GPTCloneBench  {

public boolean isPrime ()  {
	
    double d = (double) value;
		
    int upperBound = (int) Math.sqrt(d);
		
    for (int i = 2;
		
    i <= upperBound;
		 i ++)  {
		
        if (value % i == 0) return false;
			
    
		}
    return true;
		

	}


}