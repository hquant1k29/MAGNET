public class GPTCloneBench  {

 
  public int solution(final int X, final int [] A)  {
	
      Map<Integer, Boolean> emptyPosition = new HashMap<Integer, Boolean>();
		
      for (int i=1;
		 i <= X;
		 i++)  {
		 
          emptyPosition.put(i, true);
			
      
		}
      for (int i=0;
		 i < A.length;
		 i++)  {
		 
          emptyPosition.put(A[i], false );
			
          if (emptyPosition.values().stream().allMatch(e -> e == false))  {
			
             return i;
				
          
			}
      
		}
      return -1;
		

	}


}