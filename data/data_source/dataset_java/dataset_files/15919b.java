public class GPTCloneBench  {

 
public int solution (int X, int [] A)  {
	
    int arrayLength = A.length;
		
    if (X > arrayLength) 
        return - 1;
		
    int [] isFilled = new int [X];
		
    for (int i = 0;
		 i < X;
		 i++)  {
		
        isFilled[i] = 0;
			
    
		}
    int result = 0;
		
    for (int i = 0;
		 i <= arrayLength;
		 i++)  {
		
        if (A[i] <= X && isFilled[A[i] - 1] == 0)  {
			
            isFilled[A[i] - 1] = 1;
				
            result += 1;
				
        
			}
        if (result == X) 
            return i;
			
    
		}
    return - 1;
		

	}


}