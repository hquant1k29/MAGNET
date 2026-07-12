public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int n = A.length;
		 
    int sum1 = (X*(X+1))/2;
		
    Set<Integer> set = new HashSet<Integer>();
		
    int sum2 = 0;
		
    for(int i=0;
		 i<n ;
		i++)
     {
		
        if(A[i]<=X)  {
			
            set.add(A[i]);
				
            sum2 += A[i];
				
        
			}
        if(sum1 == sum2 && set.size() == X) 
            return i;
			 
    
		} 
    return -1;
		

	}


}