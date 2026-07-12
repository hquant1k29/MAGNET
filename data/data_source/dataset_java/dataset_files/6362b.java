public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int ans = -1;
		
    int x = 0;
		
    boolean[] check = new boolean[X + 1];
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!check[A[i]])  {
			
            x++;
				
            if (x == X)  {
				
                return i;
					
            
				}
            check[A[i]] = true;
				
        
			}
    
		}
    return ans;
		

	}


}