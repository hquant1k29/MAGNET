public class GPTCloneBench  {

 static int search (int [] A, int K)  {
	
    int left = 0;
		
    int right = A.length - 1;
		
    int middle;
		
    while (left <= right)  {
		
        middle = (right - left) / 2 + left;
			
        if (A [middle] == K)  {
			
          return middle;
				
        
			} else if (A [middle] < K)  {
			
          left = middle + 1;
				
        
			} else  {
			
          right = middle - 1;
				
        
			}
    
		}
    return -1;
		

	}


}