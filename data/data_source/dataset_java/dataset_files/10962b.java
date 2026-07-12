public class GPTCloneBench  {

  boolean isPrime (int x)  {
	
    if (x == 1)
        return false;
		
    int i = 2;
		
    while (i * i <= x)  {
		
        if (x % i == 0)  {
			
            return false;
				
        
			}
        i++;
			
    
		}
    return true;
		

	}


}