public class GPTCloneBench  {

 public static int binarySearch(int intToSearch, int [] sortedArray)  {
	
	int low = 0;
		
	int high = sortedArray.length - 1;
		
	
	while(low <= high)  {
		
		int middle = (low + high) / 2;
			
		
		if (intToSearch < sortedArray[middle])  {
			
			high = middle - 1;
					
		
			} else if (intToSearch > sortedArray[middle])  {
			 
			low = middle + 1;
				
		
			} else  {
			
			return middle;
				
		
			}
	
		}
	return -1;
		

	}


}