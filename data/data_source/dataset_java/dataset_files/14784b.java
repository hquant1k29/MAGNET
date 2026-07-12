public class GPTCloneBench  {

public static int binarySearch(int[] array, int value, int low, int high)  {
	
    while (low <= high)  {
		
        int middle = low + ((high - low) / 2);
			
        if (value < array[middle])
            high = middle - 1;
			
        else if (value > array[middle])
            low = middle + 1;
			
        else
            return middle;
			
    
		}
    return -1;
		

	}


}