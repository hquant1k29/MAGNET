public class GPTCloneBench  {

 public static int solution(int X, int[] A)  {
	 
    HashMap<Integer, Integer> hm = new HashMap<>();
		 
    int ans = -1;
		 
    int x = 0;
		 
    for (int i = 0;
		 i < A.length;
		 i++)  {
		 
        if (hm.put(A[i], A[i]) == null)  {
			 
            x += 1;
				 
            if (x == X)  {
				 
                return i;
					 
            
				} 
        
			} 
    
		} 
    return ans;
		 

	} 


}