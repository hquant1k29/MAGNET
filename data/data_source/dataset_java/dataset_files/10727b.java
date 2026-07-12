public class GPTCloneBench  {

public static int binarySearch(int intToSearch, int [] sortedArray)  {
	
    int lower = 0;
		
    int upper = sortedArray.length;
		
    while (lower < upper)  {
		
        int mid = (lower + upper) >>> 1;
			
        if (intToSearch == sortedArray[mid]) return mid;
			
        else if (intToSearch < sortedArray[mid]) upper = mid;
			
        else lower = mid + 1;
			
    
		}
    return -1;
		

	}


}