public class GPTCloneBench  {

  public static int solution (int X, int [] A)  {
	
    ArrayList<Integer> list = new ArrayList<>();
		 
    boolean[] present = new boolean[X];
		 
    for (int i = 0;
		 i <A.length;
		 i++)  {
		
        try  {
			
            if (!present[A[i]-1])  {
				
                list.add(A[i]-1);
					
                present[A[i]-1] = true;
					 
            
				}
        
			} catch (ArrayIndexOutOfBoundsException e)  {
			
			}
        if (list.size() == X)  {
			
            return i;
				 
        
			}
    
		}
    return -1;
		 

	}


}