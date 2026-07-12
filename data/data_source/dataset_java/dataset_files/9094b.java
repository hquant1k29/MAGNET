public class GPTCloneBench  {

public int solution_v4(final int X, final int[] A)  {
	
    LinkedList<Integer> emptyPosition = new LinkedList<>();
		
    for (int i = 1;
		 i <= X;
		 i++)  {
		
        emptyPosition.add(i);
			
    
		}
    for(int i = 0;
		 i < A.length;
		 i++)  {
		
        emptyPosition.remove(Integer.valueOf(A[i]));
			
        if (emptyPosition.isEmpty())  {
			
            return i;
				
        
			}
    
		}
    return -1;
		

	}


}