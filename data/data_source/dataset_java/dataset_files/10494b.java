public class GPTCloneBench  {

 public static int binarySearch(int intToSearch, int[] sortedArray)  {
	
    int start = 0;
		
  	int end = sortedArray.length - 1;
		
  	int mid = -1;
		  	while (start <= end)  {
		
  		mid = start + (end - start) / 2;
			  		if (intToSearch == sortedArray[mid])  {
			
  			return mid;
				
  		
			} else if (intToSearch < sortedArray[mid])  {
			
  			end = mid - 1;
				
  		
			} else  {
			
  			start = mid + 1;
				
  		
			}
  	
		}
  	return -1;
		

	}

}