public class GPTCloneBench  {

  public static int solution (int X, int [] A)  {
	
    int[] count = new int[X];
		 
    int numberOfUniqueValues = 0;
		 
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        try  {
			
            if (count[A[i]-1] == 0)  {
				
            numberOfUniqueValues ++;
					
            
				}
            count[A[i]-1]++;
				
        
			} catch (ArrayIndexOutOfBoundsException e)  {
			
			}
        if (numberOfUniqueValues == X)  {
			
            return i;
				 
        
			}
    
		}
    return -1;
		 

	}


}