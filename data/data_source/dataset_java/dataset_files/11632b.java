public class GPTCloneBench  {

 public static int solution (int X, int [] A)  {
	
    int indices[] = new int[X];
		
    int count = 0;
		
    int ans = -1;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		 
        if (indices[A[i]-1] == 0)  {
			 
            indices[A[i]-1] = A[i];
				
            count++;
				 
            if (count == X)  {
				 
                ans = i;
					
                break;
					
            
				} 
        
			} 
    
		}
    return ans;
		

	}


}