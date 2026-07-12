public class GPTCloneBench  {

 static int search(int[] arr, int K) {
	
    int lo = 0;
		
    int hi = arr.length - 1;
		
    int mid;
		
    while(lo <= hi) {
		
        mid = (hi - lo) / 2 + lo;
			
        if(arr[mid] == K) {
			
            return mid;
				
        
			}else if(arr[mid] > K) {
			
            hi = mid - 1;
				
        
			}else {
			
            lo = mid + 1;
				
        
			}
    
		}
    return -1;
		

	}


}