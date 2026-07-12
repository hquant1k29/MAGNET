public class GPTCloneBench  {

public int[] rotate(int[] nums, int k) {
	
  ArrayDeque<Integer> deque = new ArrayDeque<Integer>();
		
  for(int num: nums) deque.addLast(num);
		
  int r = k%nums.length;
		
  for(int i=0;
		i<r;
		i++)  {
		
      int num = deque.removeLast();
			
      deque.addFirst(num);
			
   
		}
   for(int i=0;
		i<nums.length;
		i++) nums[i] = deque.pop();
		
   return nums;
		

	}


}