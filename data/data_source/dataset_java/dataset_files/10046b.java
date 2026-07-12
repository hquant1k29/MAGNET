public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int[] emptyPosition = new int[X + 1];
		
    int sum = X;
		    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (emptyPosition[A[i]] == 0)  {
			
            emptyPosition[A[i]] = 1;
				
            sum--;
				
        
			}
        if (sum == 0)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}