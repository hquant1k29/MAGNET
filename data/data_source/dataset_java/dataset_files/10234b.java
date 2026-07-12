public class GPTCloneBench  {

 public static int binarySearch(int intToSearch, int[] sortedArray)  {
	  
    int start = 0;
		  
    int end = sortedArray.length - 1;
		  
  
    while (start <= end)  {
		  
        int mid = start + (end - start) / 2;
			  
  
        if (sortedArray[mid] == intToSearch)  {
			  
            return mid;
				  
        
			}  
        else if (sortedArray[mid] > intToSearch)  {
			  
            end = mid - 1;
				  
        
			}  
        else  {
			  
            start = mid + 1;
				  
        
			}  
    
		}  
    return -1;
		  

	}


}