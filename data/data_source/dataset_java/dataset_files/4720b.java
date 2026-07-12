public class GPTCloneBench  {

 public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
    int low = 0;
		
    int high = sortedArray.length - 1;
		
    while (low <= high)  {
		
        int mid = low + (high - low) / 2;
			
        if (intToSearch < sortedArray [mid]) high = mid - 1;
			
        else if (intToSearch > sortedArray [mid]) low = mid + 1;
			
        else return mid;
			
    
		}
    return -1;
		

	}


}