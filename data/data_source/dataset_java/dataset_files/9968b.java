public class GPTCloneBench  {

 public static int singleNumber(int[] nums)  {
	
    int answer = 0;
		
    List<Integer> list = new ArrayList<> ();
		
    for (int i = 0;
		 i < nums.length;
		 i ++)  {
		
        if (list.contains (nums[i]))
            list.remove (nums[i]);
			
        else
            list.add (nums[i]);
			
    
		}
    answer = list.get (0);
		
    return answer;
		

	}


}