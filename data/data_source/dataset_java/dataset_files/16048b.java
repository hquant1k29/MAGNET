public class GPTCloneBench  {

  public static int solution (int X, int [] A)  {
	
    boolean[] check = new boolean[X];
		 
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        try  {
			
            check[A[i]-1] = true;
				
        
			} catch (ArrayIndexOutOfBoundsException e)  {
			
			}
        if (allChecked(check))  {
			
            return i;
				 
        
			}
    
		}
    return -1;
		 

	} 


}