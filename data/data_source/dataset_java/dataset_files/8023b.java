public class GPTCloneBench  {

 static int search(int[] array, int K) {
	
    int low = 0;
		
    int high = array.length - 1;
		
    int mid;
		
    
    while(low <= high) {
		
        mid = (high - low) / 2 + low;
			
        if(array[mid] < K) {
			
            low = mid + 1;
				
        
			}else if(array[mid] == K) {
			
            return mid;
				
        
			}else {
			
            high = mid - 1;
				
        
			}
    
		}
    
    return -1;
		

	}


}