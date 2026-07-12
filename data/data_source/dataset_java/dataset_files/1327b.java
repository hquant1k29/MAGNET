public class GPTCloneBench  {

public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
    int leftIndex = 0;
		
    int rightIndex = sortedArray.length - 1;
		
    while (leftIndex <= rightIndex)  {
		
        int midIndex = leftIndex + (rightIndex - leftIndex) / 2;
			
        if (intToSearch < sortedArray [midIndex]) rightIndex = midIndex - 1;
			
        else if (intToSearch > sortedArray [midIndex]) leftIndex = midIndex + 1;
			
        else return midIndex;
			
    
		}
    return -1;
		

	}


}