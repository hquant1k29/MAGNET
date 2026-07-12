public class GPTCloneBench  {

 public int solution (int n)  {
	
	int res = 0;
		
	while (n > 0)  {
		
		if ((n & 1) == 1)  {
			
			int temp = 0;
				
			do  {
				
				if ((n & 1) != 1)  {
					
					temp++;
						
				
					} else  {
					
					break;
						
				
					}
				n >>= 1;
					
			
				}while (n > 0);
				
			res = Math.max(res, temp);
				
		
			} 
		n >>= 1;
			
	
		}
	return res;
		

	}


}