public class GPTCloneBench  {

public int solution_v10(final int X, final int[] A)  {
	
    List<Integer> emptyPosition = new ArrayList<>();
		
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