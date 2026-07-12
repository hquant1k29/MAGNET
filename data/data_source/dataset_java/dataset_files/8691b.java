public class GPTCloneBench  {

 public static int solution(int X, int[] A)  {
	 
    BitSet bs = new BitSet();
		 
    int ans = -1;
		 
    int x = 0;
		 
    for (int i = 0;
		 i < A.length;
		 i++)  {
		 
        if (!bs.get(A[i]))  {
			 
            bs.set(A[i]);
				 
            x += 1;
				 
            if (x == X)  {
				 
                return i;
					 
            
				} 
        
			} 
    
		} 
    return ans;
		 

	} 


}