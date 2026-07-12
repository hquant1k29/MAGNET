public class GPTCloneBench  {

private void sort(int[] nums, int left, int right)  {
	    if (right <= left) return;
		
    int pivotIndex = partition(nums, left, right);
		
    sort(nums, left, pivotIndex-1);
		
    sort(nums, pivotIndex+1, right);
		

	}


}