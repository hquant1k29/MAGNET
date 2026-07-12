public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int ans = -1;
		
    int x = 0;
		
    HashMap<Integer, Boolean> map = new HashMap<>();
		 
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
    	if (!map.containsKey(A[i]))  {
			
            map.put(A[i], Boolean.TRUE);
				
            x++;
				
            if (x == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return ans;
		

	}


}