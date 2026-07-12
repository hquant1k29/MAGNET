public class GPTCloneBench  {

boolean isPerfectSquare (long number)  {
	
    if (number < 0) return false;
		
    if (number < 2) return true;
		
    int i = 0;
		 
    while (true)  {
		
        long square = squareTable [i];
			
        if (square > number) return false;
			
        if (number % square == 0)  {
			
            number /= square;
				
            if (number == 1) return true;
				
        
			}
        i ++;
			
    
		}

	}


}