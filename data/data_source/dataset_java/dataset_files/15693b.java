public class GPTCloneBench  {

  public static int solution (int X, int [] A)  {
	
    boolean[] visited = new boolean[X];
		 
    int numVisited = 0;
		 
    for (int i = 0;
		 i <A.length;
		 i++)  {
		
        try  {
			
            if (!visited[A[i]-1])  {
				
                visited[A[i]-1] = true;
					
                numVisited ++;
					 
            
				}
        
			} catch (ArrayIndexOutOfBoundsException e)  {
			
			}
        if (numVisited == X)  {
			
            return i;
				 
        
			}
    
		}
    return -1;
		 

	}


}