public class GPTCloneBench  {

 static int search(int[] arr, int K) {
	
    int low = 0;
		
    int high = arr.length - 1;
		
    
    while(low <= high ) {
		
        int mid = low + (high - low) / 2;
			
        if(arr[mid] == K) {
			
            return mid;
				
        
			}else if(arr[mid] < K) {
			
            low = mid + 1;
				
        
			}else {
			
            high = mid - 1;
				
        
			}
    
		}
    return -1;
		

	}


}