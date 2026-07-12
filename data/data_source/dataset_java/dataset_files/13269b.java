public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    boolean[] visited = new boolean[X+1];
		
    int left=X;
		
    for(int i=0;
		 i<A.length;
		 i++) {
		
        if(!visited[A[i]])  {
			
            visited[A[i]]=true;
				
            left--;
				
        
			}
        if(left == 0) return i;
			
    
		}
    return -1;
		

	}


}