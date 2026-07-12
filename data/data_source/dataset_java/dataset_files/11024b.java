public class GPTCloneBench  {

 boolean isPerfectSquare (long number)  {
	
    if (number < 0) return false;
		
    if (number == 0 || number == 1) return true;
		
    int i = 2;
		
    while (true)  {
		
        long square = i * i;
			
        if (square > number) return false;
			
        if (number % square == 0) number /= square;
			
        i ++;
			
        if (number == 1) return true;
			
    
		}

	}


}