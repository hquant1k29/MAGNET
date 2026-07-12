public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int arr[] = new int[X];
		
    int filled = 0;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (A[i] <= X && arr[A[i] - 1] == 0)  {
			
            arr[A[i] - 1] = 1;
				
            filled++;
				
            if (filled == X)  {
				
                return i;
					
            
				}
        
			}
    
		}
    return -1;
		

	}


}