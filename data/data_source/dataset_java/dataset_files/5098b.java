public class GPTCloneBench  {

public static int binarySearch (int intToSearch, int [] sortedArray)  {
	
    int first = 0;
		
    int last = sortedArray.length - 1;
		
    while (first <= last)  {
		
        int midIndex = (first + last) / 2;
			
        if (intToSearch < sortedArray [midIndex]) last = midIndex-1;
			
        else if (intToSearch > sortedArray [midIndex]) first = midIndex+1;
			
        else return midIndex;
			
     
		}
    return -1;
		

	}


}