public class GPTCloneBench  {

 boolean isPrime (int x)  {
	
    if (x == 1) 
        return false;
		
    for (int i = 2;
		 i * i <= x;
		 i ++)  {
		
        int mod = x % i;
			
        if (mod == 0)  {
			
            return false;
				
        
			}
    
		}
    return true;
		

	}


}