public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
    int[] seen = new int[X + 1];
		
    int sum1 = 0, sum2 = 0;
		
    for (int i = 0;
		
    i <= X;
		 i ++)  {
		
        sum1 += i;
			
        seen[i] = 1;
			
    
		}
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (seen[A[i]] == 0) continue;
			
        seen[A[i]] = 0;
			
        sum2 += A [i];
			
        if (sum1 == sum2) return i;
			
    
		}
    return - 1;
		

	}


}