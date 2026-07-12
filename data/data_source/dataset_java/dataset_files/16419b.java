public class GPTCloneBench  {

public static int binarySearch(int intToSearch, int [] sortedArray)  {
	
    for (int lower = 0, upper = sortedArray.length - 1;
		 lower <= upper;
		)  {
		
        int mid = (lower + upper) >>> 1;
			
        if (intToSearch == sortedArray[mid]) return mid;
			
        else if (intToSearch < sortedArray[mid]) upper = mid - 1;
			
        else lower = mid + 1;
			
    
		}
    return -1;
		

	}


}