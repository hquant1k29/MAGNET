public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int[] visited = new int[X + 1];
		
    int sum1 = (X*X+X)/2, sum2 = 0;
		
    for (int i = 0;
		 i < A.length;
		 i ++)  {
		
        if (visited[A[i]] != 0)  {
			
            continue;
				
        
			}
        visited[A[i]] += 1;
			
        sum2 += A[i];
			
        if (sum1 == sum2)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}