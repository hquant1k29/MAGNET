public class GPTCloneBench  {

public int [] rotate (int [] nums, int pivot)  {
	
    if (pivot > nums.length) pivot = pivot % nums.length;
		
    int [] result = new int [nums.length];
		
    System.arraycopy (nums, pivot + 1, result, 0, pivot);
		
    System.arraycopy (nums, 0, result, pivot + 1, nums.length - 1);
		
    nums = result;
		
    return result;
		

	}


}