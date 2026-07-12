public class GPTCloneBench  {

 static int search (int[] list, int K)  {
	
    int bottom = 0;
		
    int top = list.length - 1;
		
    int middle;
		
    while (bottom <= top) {
		
        middle = (top - bottom) / 2 + bottom;
			
        if(list[middle] == K) {
			
          return middle;
				
        
			} else if (list[middle] < K) {
			
          bottom = middle + 1;
				
        
			} else  {
			
          top = middle - 1;
				
        
			}
    
		}
    return -1;
		

	}


}