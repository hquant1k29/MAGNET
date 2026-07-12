public class GPTCloneBench  {

 public static int solution(int X, int[] A)  {
	 
    boolean[] counter = new boolean[X + 1];
		 
    int ans = -1;
		 
    int x = 0;
		 
    for (int i = 0;
		 i < A.length;
		 i++)  {
		 
        if (!counter[A[i]])  {
			 
            counter[A[i]] = true;
				 
            x += 1;
				 
            if (x == X)  {
				 
                return i;
					 
            
				} 
        
			} 
    
		} 
    return ans;
		 

	} 


}