public class GPTCloneBench  {

 public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
    int startIndex = 0;
		
    int endIndex = sortedArray.length - 1;
		
    while (startIndex <= endIndex)  {
		
        int midIndex = startIndex + (endIndex - startIndex) / 2;
			
        if (intToSearch < sortedArray [midIndex]) endIndex = midIndex - 1;
			
        else if (intToSearch > sortedArray [midIndex]) startIndex = midIndex + 1;
			
        else return midIndex;
			
    
		}
    return -1;
		

	}


}