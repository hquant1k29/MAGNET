public class GPTCloneBench  {

  public int solution (int X, int [] A)  {
	
    boolean[] visited = new boolean[X+1];
		
    int countVisited = 0;
		
    for (int i = 0;
		
        i < A.length;
		 i ++)  {
		
        if (!visited[A[i]])  {
			
            visited[A[i]] = true;
				
            countVisited++;
				
            if(countVisited == X) return i;
				
        
			} 
    
		}
    return -1;
		

	}


}