public class GPTCloneBench  {

 public int solution (int X, int [] A)  {
	
    int n = A.length;
		 
    int[] array = new int[X+1];
		 
    int sum =0, index = -1;
		 
    for (int i = 0;
		 i < n;
		 i++)  {
		
        if (A[i]<=X && array[A[i]] == 0 )  {
			 
            array[A[i]]++;
				
            sum += A[i];
				
        
			}  
        if ( sum == X * (X + 1) / 2)  {
			 
            index= i;
				
            break;
				
        
			}
    
		}
    return index;
		

	} 


}