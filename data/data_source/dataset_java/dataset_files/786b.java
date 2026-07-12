public class GPTCloneBench  {

 public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
    int lowerLimit = 0;
		
    int upperLimit = sortedArray.length - 1;
		
    while (lowerLimit <= upperLimit)  {
		
        int midIndex = lowerLimit + (upperLimit - lowerLimit) / 2;
			
        if (intToSearch < sortedArray [midIndex]) upperLimit = midIndex - 1;
			
        else if (intToSearch > sortedArray [midIndex]) lowerLimit = midIndex + 1;
			
        else return midIndex;
			
    
		}
    return -1;
		

	}


}