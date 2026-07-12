public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean[] visited = new boolean[X + 1];
		
    int counter = X;
		
    int sum1 = X * (X + 1) / 2;
		
    int sum2 = 0;
		    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && !visited[A[i]])  {
			
            visited[A[i]] = true;
				
            sum2 += A[i];
				
            if (sum1 == sum2)
                return i;
				
        
			}
    
		}
    return -1;
		

	}


}