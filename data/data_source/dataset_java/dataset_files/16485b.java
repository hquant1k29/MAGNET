public class GPTCloneBench  {

 public static int binarySearch(int intToSearch, int[] sortedArray)  {
	
    int min = 0;
		
    int max = sortedArray.length - 1;
		
    int mid = -1;
		    while (min <= max)  {
		
        mid = min + (max - min) / 2;
			        if (intToSearch == sortedArray[mid])  {
			
            return mid;
				
        
			}        if (intToSearch > sortedArray[mid])  {
			
            min = mid + 1;
				
        
			} else  {
			
            max = mid -1;
				
        
			}
    
		}
    return -1;
		

	} 


}