public class GPTCloneBench  {

public void sort(int[] a, int low, int high)  {
	
    if (low < high)  {
		
        int middle = low + (high - low) / 2;
			 
        sort(a, low, middle);
			 
        sort(a, middle + 1, high);
			
        merge(a, low, middle, high);
			
    
		}

	}


}