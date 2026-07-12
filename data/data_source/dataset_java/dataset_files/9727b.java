public class GPTCloneBench  {

public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
	int lower, mid, upper;
		
	lower = 0;
		
	upper = sortedArray.length - 1;
		
	
	while (lower <= upper)  {
		
	    mid = lower + (upper - lower) / 2;
			
	    if (intToSearch == sortedArray[mid]) 
	    	return mid;
			 
	    else if (intToSearch > sortedArray[mid]) 
	    	lower = mid + 1;
				 
	    else 
	    	upper = mid - 1;
			 	    
	
		}
	return -1;
		 

	}


}