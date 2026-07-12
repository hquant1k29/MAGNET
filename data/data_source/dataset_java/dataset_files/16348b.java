public class GPTCloneBench  {

 public static int solution (int x, int [] A) {
	
    boolean[] visited = new boolean[x];
		
    int numVisited = 0;
		
    for(int i = 0;
		 i < A.length;
		 i++) {
		
        if(A[i] <= x && !visited[A[i]-1]) {
			
            visited[A[i]-1] = true;
				
            numVisited++;
				
        
			}
        if(numVisited == x) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}