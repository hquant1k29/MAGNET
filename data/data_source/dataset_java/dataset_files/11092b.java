public class GPTCloneBench  {

 boolean isPrime (int x)  {
	
    if (x == 1) 
        return false;
		
    for (int i = 2;
		 i * i <= x;
		 i += 2)  {
		
        if (x % i == 0)
            return false;
			
        i++;
			
    
		}
    return true;
		

	}


}