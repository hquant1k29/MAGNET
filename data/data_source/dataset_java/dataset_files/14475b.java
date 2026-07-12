public class GPTCloneBench  {

 boolean isPerfectSquare (long number)  {
	
    if (number < 0) return false;
		
    if (number == 0 || number == 1) return true;
		
    long odd = 1;
		
    while (true)  {
		
        if (number % odd == 0) number /= odd;
			
        odd += 2;
			
        if (number == 1) return true;
			
        if (odd > number) return false;
			
    
		}

	}


}