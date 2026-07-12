public class GPTCloneBench  {

boolean isPrime (int x)  {
	
    int i = 2;
		
    while (i * i <= x)  {
		
        if (x % i == 0)  {
			
            return false;
				
        
			}
        i = i + 1;
			
    
		}
    return true;
		

	}


}