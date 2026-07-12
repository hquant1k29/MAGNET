public class GPTCloneBench  {

 static int search(int[] A, int K)  {
	
    int low = 0;
		
    int high = A.length - 1;
		
    int mid;
		
    while (low <= high)  {
		
        mid = (high - low) / 2 + low;
			
        if (A[mid] == K)  {
			
            return mid;
				
        
			} else if (A[mid] > K)  {
			
            high = mid - 1;
				
        
			} else  {
			
            low = mid + 1;
				
        
			}
    
		}
    return -1;
		

	}


}