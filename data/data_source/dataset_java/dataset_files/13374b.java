public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    boolean[] visited = new boolean[X+1];
		
    int visitedNumberCount = 0;
		
    for (int i=0;
		 i<A.length;
		 i++)  {
		
        if(!visited[A[i]]) {
			
            visited[A[i]] = true;
				
            visitedNumberCount++;
				
        
			} 
        if(visitedNumberCount == X) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}