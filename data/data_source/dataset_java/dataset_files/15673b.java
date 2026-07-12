public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int[] leaves = new int[X];
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        leaves[A[i]] = 1;
			
        if (leaves[X - 1] == 1) return i;
			
    
		}
    return - 1;
		

	}


}