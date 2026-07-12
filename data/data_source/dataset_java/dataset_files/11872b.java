public class GPTCloneBench  {

public int[] zeroFront(int[] nums)  {
	
    if (nums == null) return null;
		
    Deque<Integer> deque = new ArrayDeque<>();
		
    for (int num : nums) if (num == 0) deque.addFirst(num);
		 else deque.addLast(num);
		
    return deque.stream().mapToInt(i->i).toArray();
		

	}


}