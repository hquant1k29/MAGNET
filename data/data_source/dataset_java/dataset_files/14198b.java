public class GPTCloneBench  {

private void sort(int[] arr, int from, int to)  {
	    if (from < to)  {
		
        int divideIndex = partition(arr, from, to);
			
        sort(arr, from, divideIndex - 1);
			
        sort(arr, divideIndex, to);
			
    
		}

	}


}