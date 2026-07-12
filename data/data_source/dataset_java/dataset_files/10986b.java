public class GPTCloneBench  {

private void sort(int[] array, int left, int right)  {
	    if (left < right)  {
		        int pivot = partition(array, left, right);
			        sort(array, left, pivot - 1);
			
        sort(array, pivot + 1, right);
			
    
		}

	}


}