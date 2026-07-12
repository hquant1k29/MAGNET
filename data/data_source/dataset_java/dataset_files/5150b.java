public class GPTCloneBench  {

 public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
    int min = 0;
		
    int max = sortedArray.length - 1;
		
    while (min <= max)  {
		
        int mid = min + (max - min) / 2;
			
        if (intToSearch < sortedArray [mid]) max = mid - 1;
			
        else if (intToSearch > sortedArray [mid]) min = mid + 1;
			
        else return mid;
			
    
		}
    return -1;
		

	}


}