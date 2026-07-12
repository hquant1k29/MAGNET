public class GPTCloneBench  {

 boolean isPrime (int x)  {
	
    if (x == 1) 
        return false;
		
    int i = 2;
		
    do  {
		
        if (x % i == 0)
            return false;
			
        i++;
			
    
		}
    while (i * i <= x);
		
    return true;
		

	}


}