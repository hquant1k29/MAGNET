public class GPTCloneBench  {

 public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
    int begin = 0;
		
    int end = sortedArray.length - 1;
		
    while (begin <= end)  {
		
        int middle = begin + (end - begin) / 2;
			
        if (intToSearch < sortedArray [middle]) end = middle - 1;
			
        else if (intToSearch > sortedArray [middle]) begin = middle + 1;
			
        else return middle;
			
    
		}
    return -1;
		

	}


}