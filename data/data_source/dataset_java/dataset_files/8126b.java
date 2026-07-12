public class GPTCloneBench  {

 static int search(int[] list, int K) {
	
    int min = 0;
		
    int max = list.length - 1;
		
    int mid;
		
    while(min <= max) {
		
        mid = (max - min) / 2 + min;
			
        if(list[mid] < K) {
			
            min = mid + 1;
				
        
			}else if(list[mid] == K) {
			
            return mid;
				
        
			}else {
			
            max = mid - 1;
				
        
			}
    
		}
    return -1;
		

	}


}