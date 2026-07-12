public class GPTCloneBench  {

  public static int solution (int X, int [] A)  {
	
    ArrayList<Integer> list = new ArrayList<>();
		 
    for (int i = 0;
		 i <A.length;
		 i++)  {
		
        try  {
			
            if (!list.contains(A[i]-1))  {
				
                list.add(A[i]-1);
					
            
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