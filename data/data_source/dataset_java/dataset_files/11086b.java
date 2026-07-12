public class GPTCloneBench  {

  public static int solution (int X, int [] A)  {
	
    Set<Integer> set = new HashSet<>();
		 
    for (int i = 0;
		 i <A.length;
		 i++)  {
		
        try  {
			
            set.add(A[i]-1);
				 
        
			} catch (ArrayIndexOutOfBoundsException e)  {
			
			}
        if (set.size() == X)  {
			
            return i;
				 
        
			}
    
		}
    return -1;
		 

	}


}