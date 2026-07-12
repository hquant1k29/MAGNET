public class GPTCloneBench  {

public static int binarySearch(int[] anArray, int first, int last, int value)  {
	
    while (first <= last)  {
		
        int mid = first + (last - first) / 2;
			
        if (anArray[mid] == value)
            return mid;
			
        if (anArray[mid] < value)
            first = mid + 1;
			
        else
            last = mid - 1;
			
    
		}
    return -1;
		

	}


}