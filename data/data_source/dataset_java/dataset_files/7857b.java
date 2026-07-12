public class GPTCloneBench  {

  public static int solution (int X, int [] A)  {
	
    int[] count = new int[X];
		 
    int numValsVisited = 0;
		 
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        try  {
			
            if (count[A[i]-1] == 0)  {
				
            numValsVisited ++;
					
            
				}
            count[A[i]-1]++;
				
        
			} catch (ArrayIndexOutOfBoundsException e)  {
			
			}
        if (numValsVisited == X)  {
			
            return i;
				 
        
			}
    
		}
    return -1;
		 

	}


}