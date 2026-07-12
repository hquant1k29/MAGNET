public class GPTCloneBench  {

public void sort(int[] data, int start, int high)  {
	
    if (start < high)  {
		
        int mid = (start + high) / 2;
			 
        sort(data, start, mid);
			 
        sort(data, mid + 1, high);
			 
        merge(data, start, mid, high);
			
    
		}

	}


}