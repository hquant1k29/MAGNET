public class GPTCloneBench  {

public static int binarySearch(int[] array, int first, int last, int value)  {
	
    while (true)  {
		
        if (first > last)
            return -1;
			
        int mid = (first + last) / 2;
			
        if (value == array[mid])
            return mid;
			
        else if (value < array[mid])
            last = mid - 1;
			
        else
            first = mid + 1;
			
    
		}

	}


}