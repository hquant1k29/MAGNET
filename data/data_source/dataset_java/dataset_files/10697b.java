public class GPTCloneBench  {

  public int solution(int X, int[] A)  {
	
    int[] leaves = new int[X+1];
		
    int total = X;
		
    for (int i = 0;
		 i<A.length;
		 i++)  {
		
        if (leaves[A[i]] == 0)  {
			
            leaves[A[i]]++;
				
            total--;
				
        
			}
        if (total == 0)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}