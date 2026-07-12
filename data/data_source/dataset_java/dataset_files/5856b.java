public class GPTCloneBench  {

boolean isPrimeOrOdd (int x)  {
	
    for (int i = 2;
		
    i * i <= x;
		 i ++)  {
		
        if (x % i == 0)  {
			
            return false;
				
        
			} 
        else if (x % 2 == 1)  {
			 
            return true;
				
        
			}
    
		}
    return true;
		

	}


}