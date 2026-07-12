public class GPTCloneBench  {

 public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
    int botIndex = 0;
		
    int topIndex = sortedArray.length - 1;
		
    while (botIndex <= topIndex)  {
		
        int midIndex = botIndex + (topIndex - botIndex) / 2;
			
        if (intToSearch < sortedArray [midIndex]) topIndex = midIndex - 1;
			
        else if (intToSearch > sortedArray [midIndex]) botIndex = midIndex + 1;
			
        else return midIndex;
			
    
		}
    return -1;
		

	}


}