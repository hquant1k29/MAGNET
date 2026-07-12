public class GPTCloneBench  {

 public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
    int start = 0;
		
    int finish = sortedArray.length - 1;
		
    while (start <= finish)  {
		
        int mid = start + (finish - start) / 2;
			
        if (intToSearch < sortedArray [mid]) finish = mid - 1;
			
        else if (intToSearch > sortedArray [mid]) start = mid + 1;
			
        else return mid;
			
    
		}
    return -1;
		

	}


}