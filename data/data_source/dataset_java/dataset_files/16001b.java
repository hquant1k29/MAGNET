public class GPTCloneBench  {

public int solution(int X, int[] A)  {
	
    int[] arr = new int[X];
		
    int req = X;
		
    for (int i = 0;
		 i < A.length;
		 i++)  {
		
        if (arr[A[i] - 1] == 0)  {
			
            arr[A[i] - 1]++;
				
            req--;
				
        
			}
        if (req == 0)
            return i;
			
    
		}
    return -1;
		

	}


}