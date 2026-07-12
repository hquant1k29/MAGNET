public class GPTCloneBench  {

public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
    int initial = 0;
		
    int upperIndex = sortedArray.length - 1;
		
    while (initial <= upperIndex)  {
		
        int middle = initial + (upperIndex - initial) / 2;
			
        if (intToSearch < sortedArray [middle]) upperIndex = middle - 1;
			
        else if (intToSearch > sortedArray [middle]) initial = middle + 1;
			
        else return middle;
			
    
		}
    return - 1;
		

	}


}