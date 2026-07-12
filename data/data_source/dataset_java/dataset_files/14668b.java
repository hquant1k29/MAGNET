public class GPTCloneBench  {

private void sort(int[] arr, int start, int end)  {
	    if (start < end)  {
		        int mid = divide(arr, start, end);
			
        sort(arr, start, mid - 1);
			
        sort(arr, mid + 1, end);
			
    
		}

	}


}