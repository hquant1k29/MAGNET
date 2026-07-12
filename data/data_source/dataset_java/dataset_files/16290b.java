public class GPTCloneBench  {

 bool isPrime(int n)
 {
	
    int prime = 1;
		
    if (n < 2) prime = 0;
		
    else if (n == 2) prime = 1;
		
    else if (n % 2 == 0) prime = 0;
		    int divisor;
		
    for (divisor = 3;
		 divisor * divisor <= n;
		 divisor += 2)
     {
		
        if (n % divisor == 0) prime = 0;
			
    
		}    return prime;
		

	}


}