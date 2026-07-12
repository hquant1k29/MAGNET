public class GPTCloneBench  {

public static int binarySearch(int intToSearch, int [] sortedArray)  {
	
    int lower = 0, upper = sortedArray.length - 1, mid;
		
    if (lower <= upper)  {
		
        do  {
			
            mid = lower + ((upper - lower) / 2);
				
            if (intToSearch < sortedArray[mid]) upper = mid - 1;
				
            else if (intToSearch > sortedArray[mid]) lower = mid + 1;
				
            else return mid;
				
        
			} while (lower <= upper);
			
    
		}
    return -1;
		

	}


}