public class GPTCloneBench  {

 public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
    int lowerBound = 0;
		
    int upperBound = sortedArray.length - 1;
		
    while (lowerBound <= upperBound)  {
		
        int middleIndex = lowerBound + (upperBound - lowerBound) / 2;
			
        if (intToSearch < sortedArray [middleIndex]) upperBound = middleIndex - 1;
			
        else if (intToSearch > sortedArray [middleIndex]) lowerBound = middleIndex + 1;
			
        else return middleIndex;
			
    
		}
    return -1;
		

	}


}