public class GPTCloneBench  {

 public int solution (int n)  {
	
	int result = 0;
		
	while (n > 0)  {
		
		if ((n & 1) == 1)  {
			
			int temp = 0;
				
			while ((n>>>= 1) > 0)  {
				
				if ((n & 1) == 1)  {
					
					break;
						
				
					} else  {
					
					temp ++;
						
				
					}
			
				}
			result = Math.max (result, temp);
				
		
			} else  {
			
			n>>>= 1;
				
		
			}  
	
		}
	return result;
		

	}


}