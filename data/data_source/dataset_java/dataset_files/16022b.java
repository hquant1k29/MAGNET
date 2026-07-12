public class GPTCloneBench  {

 
public int solution (int X, int [] A)  {
	
    int arrayLength = A.length;
		
    if (X > arrayLength) 
        return - 1;
		
    int [] isFilled = new int [X];
		
    Arrays.fill(isFilled, 0);
		
    int result = 0;
		    for (int i = 0;
		 i <= arrayLength - 1;
		 i++)  {
		
        if (A[i] <= X && isFilled[A[i] - 1] == 0)  {
			
            isFilled[A[i] - 1] = 1;
				
            result++;
				
        
			}        if (result == X) 
            return i;
			
    
		}
    return - 1;
		

	}


}