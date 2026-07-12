public class GPTCloneBench  {

public static int binarySearch (int anArray [], int first, int last, int value)  {
	
    if (first > last)  {
		
        return -1;
			
    
		}
    int mid = (first + last) / 2;
		
    if (value == anArray[mid])  {
		
        return mid;
			
    
		} else if (value < anArray[mid])  {
		
        return binarySearch(anArray, first, mid-1, value);
			
    
		} else  {
		
        return binarySearch(anArray, mid+1, last, value);
			
    
		}

	}


}