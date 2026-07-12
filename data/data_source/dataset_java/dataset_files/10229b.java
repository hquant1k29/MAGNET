public class GPTCloneBench  {

private void sort(int[] arr, int p, int r)  {
	    if (p<r)  {
		        int q=partition (arr, p, r);
			
        sort (arr, p, q);
			
        sort (arr, q+1, r);
			
    
		}

	}


}