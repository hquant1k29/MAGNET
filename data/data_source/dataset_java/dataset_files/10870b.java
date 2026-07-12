public class GPTCloneBench  {

 boolean isPerfectSquare (long number)  {
	
    if (number < 0) return false;
		
    if (number == 0 || number == 1) return true;
		
    long num = 3;
		
    while (true)  {
		
        if (num > number/2) return false;
			
        if (number % num == 0 && number / num == num) return true;
			
        num +=2;
			
    
		}

	}


}