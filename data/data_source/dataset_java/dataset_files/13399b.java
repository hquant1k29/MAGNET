public class GPTCloneBench  {

  public static int solution (int X, int [] A)  {
	
    HashSet<Integer> set = new HashSet<>();
		 
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        try  {
			
            if (!set.add(A[i]-1))  {
				
                set.remove(A[i] - 1);
					
            
				}
        
			} catch (ArrayIndexOutOfBoundsException e)  {
			
			}
        if (set.size() == 0)  {
			
            return i;
				
        
			}
    
		}
    return -1;
		 

	}


}