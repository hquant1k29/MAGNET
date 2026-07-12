public class GPTCloneBench  {

 public static int binarySearch(int anArray[], int first, int last, int value)  {
	
    int mid = (first + last) >> 1;
		
    while (first <= last)  {
		
        if (value == anArray[mid])  {
			
            return mid;
				
        
			} else if (value < anArray[mid])
            last = mid - 1;
			
        else
            first = mid + 1;
			
        mid = (first + last) >> 1;
			
    
		}
    return -1;
		

	}


}