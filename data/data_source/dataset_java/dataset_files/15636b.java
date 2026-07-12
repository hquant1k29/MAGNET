public class GPTCloneBench  {

public static int solution(int X, int[] A)  {
	
    boolean[] visited = new boolean[X];
		
    int unvisited = X;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (!visited[A[i] - 1])  {
			
            visited[A[i] - 1] = true;
				
            unvisited--;
				
            if (unvisited == 0)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}