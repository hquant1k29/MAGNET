public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int uniqueLeaves = 0;
		
    int res = -1;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if ((uniqueLeaves & (1 << A[i])) != 0) continue;
			
        uniqueLeaves += (1 << A[i]);
			
        if (uniqueLeaves == (1 << X) - 1) return i;
			
    
		}
    return res;
		

	}


}