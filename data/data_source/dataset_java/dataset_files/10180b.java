public class GPTCloneBench  {

 public static int binarySearch(int intToSearch, int[] sortedArray)  {
	
    int lower = 0;
		
    int upper = sortedArray.length-1;
		    while (lower <= upper)  {
		
        int midpoint = (lower + upper) / 2;
			        if (intToSearch == sortedArray[midpoint])  {
			
            return midpoint;
				
        
			} else if (intToSearch > sortedArray[midpoint])  {
			
            lower = midpoint + 1;
				
        
			} else  {
			
            upper = midpoint - 1;
				
        
			}
    
		}
    return -1;
		

	} 


}