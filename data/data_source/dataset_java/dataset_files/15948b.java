public class GPTCloneBench  {

 
public int solution (final int X, final int [] A)  {
	
    int result = -1;
		
    int[] arr = new int[X];
		
    for (int i = 0;
		 i < X;
		 i++)
        arr[i] = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X)  {
			
            arr[A[i] - 1] = A[i];
				
            result = i;
				
        
			}
    
		}
    for (int i = 0;
		 i < X;
		 i++)  {
		
        if (arr[i] == 0)
            return -1;
			
    
		}
    return result;
		

	}


}