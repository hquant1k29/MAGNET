public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] visited = new int[X + 1];
		
    int left = X;
		    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (visited[A[i]] == 0)  {
			
            visited[A[i]]++;
				
            left--;
				
            if (left == 0)
                return i;
				
        
			}
    
		}    return -1;
		

	}


}