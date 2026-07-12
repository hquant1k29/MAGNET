public class GPTCloneBench  {

 public int solution(int X, int[] A)  {
	
    HashMap<Integer, Boolean> emptyPosition = new HashMap<>();
		
    for (int i = 1;
		 i <= X;
		 i++)  {
		
        emptyPosition.put(i, false);
			
    
		}
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (emptyPosition.containsKey(A[i])) {
			
            emptyPosition.remove(A[i]);
				
        
			}
        if (emptyPosition.isEmpty()) {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}