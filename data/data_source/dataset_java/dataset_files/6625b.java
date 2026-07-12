public class GPTCloneBench  {

 public static int solution(int X, int[] A)  {
	 
    Set<Integer> counter = new HashSet<>();
		 
    int ans = -1;
		 
    int x = 0;
		 
    for (int i = 0;
		 i < A.length;
		 i++)  {
		 
        if (counter.add(A[i]))  {
			 
            x += 1;
				 
            if (x == X)  {
				 
                return i;
					 
            
				} 
        
			} 
    
		} 
    return ans;
		 

	}


}