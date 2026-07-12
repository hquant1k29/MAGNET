public class GPTCloneBench  {

 public static int singleNumber(int[] nums)  {
	
    int answer = 0;
		
    Set<Integer> set = new HashSet<>();
		
    for (int i = 0;
		 i < nums.length;
		 i ++)  {
		
        if (!set.contains (nums[i]))
            set.add (nums[i]);
			
        else
            set.remove (nums[i]);
			
    
		}
    Iterator<Integer> iterator = set.iterator();
		
    answer = iterator.next();
		
    return answer;
		

	}


}