public class GPTCloneBench  {

public static int binarySearch(int intToSearch, int [] sortedArray)  {
	
    int lower = 0;
		
    int upper = sortedArray.length - 1;
		
    while (lower < upper)  {
		
        int mid =  (lower + upper) / 2;
			
        if (intToSearch > sortedArray[mid]) lower = mid + 1;
			
        else upper = mid;
			
    
		}
    if (lower == upper && sortedArray[lower] == intToSearch) return lower;
		
    else return -1;
		

	}


}