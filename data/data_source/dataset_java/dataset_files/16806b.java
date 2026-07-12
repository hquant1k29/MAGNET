public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    int[] emptyPosition = new int[X];
		
    Arrays.fill(emptyPosition, -1);
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && emptyPosition[A[i] - 1] == -1)  {
			
            emptyPosition[A[i] - 1] = i;
				
        
			}
    
		}
    int result = Arrays.stream(emptyPosition).max().getAsInt();
		
    return result == -1 ? -1 : result;
		

	}


}