public class GPTCloneBench  {

 public static  int binarySearch(int intToSearch, int[] sortedArray)  {
	
    int start = 0;
		
    int end = sortedArray.length - 1;
		    while (start <= end)  {
		
        int midpoint = start + (end - start) / 2;
			        if (sortedArray[midpoint] == intToSearch)  {
			
            return midpoint;
				
        
			}        if (sortedArray[midpoint] > intToSearch)  {
			
            end = midpoint - 1;
				
        
			} else  {
			
            start = midpoint + 1;
				
        
			}
    
		}
    return -1;
		

	}


}