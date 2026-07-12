public class GPTCloneBench  {

public static int binarySearch(int[] arr, int low, int high, int x)  {
	
    if (high >= low)  {
		
        int mid = low + (high - low) / 2;
			
        int midVal = arr[mid];
			
        if (midVal < x)
            return binarySearch(arr, mid + 1, high, x);
			
        else if (midVal > x)
            return binarySearch(arr, low, mid - 1, x);
			
        else
            return mid;
			
    
		}
    return -1;
		

	}


}