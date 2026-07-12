public class GPTCloneBench  {

  public int solution(int X, int[] A)  {
	
    boolean[] visited = new boolean[X + 1];
		
    int count = 0;
		
    for (int i = 0;
		 i < A.length;
		 ++i)  {
		
        int value = A[i];
			
        if (!visited[value])  {
			
            visited[value] = true;
				
            ++count;
				
        
			}
        if (count == X)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}