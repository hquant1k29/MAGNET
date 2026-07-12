public class GPTCloneBench  {

 public int solution (int n)  {
	
	int result = 0;
		
	while (n > 0)  {
		
		if ((n & 1) == 1)  {
			
			int temp = 0;
				
			while (n > 0)  {
				
				if ((n & 1) != 1)  {
					
					temp++;
						
				
					} else  {
					
					break;
						
				
					}
				n >>= 1;
					
			
				}
			if (temp > result)  {
				
				result = temp;
					
			
				}
		
			}
		n >>= 1;
			
	
		}
	return result;
		

	}


}