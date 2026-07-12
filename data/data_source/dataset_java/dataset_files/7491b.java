public class GPTCloneBench  {

 public int solution (int n)  {
	
	int res = 0;
		
	while (n > 0)  {
		
		if ((n & 1) == 1)  {
			
			int temp = 0;
				
			while (n != 0)  {
				
				if ((n & 1) != 1)  {
					
					temp++;
						
				
					} else  {
					
					n = 0;
						
				
					}
				n >>>= 1;
					
			
				}
			res = Math.max(res, temp);
				
		
			}
		n >>>= 1;
			
	
		}
	return res;
		

	}


}