public class GPTCloneBench  {

 public static int solution (int x, int [] A)  {
	
	boolean[] flags = new boolean[x];
		
	int flagCount = 0;
		
	
	for (int i = 0;
		 i < A.length;
		 i++)  {
		
		if (A[i] <= x)  {
			
			if (!flags[A[i] - 1])  {
				
				flags[A[i] - 1] = true;
					
				flagCount++;
						
			
				}
			
			if (flagCount == x)  {
				
				return i;
							
			
				}
		
			}
		
	
		}
	
	return -1;
		

	}


}