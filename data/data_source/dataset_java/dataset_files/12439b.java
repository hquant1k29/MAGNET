public class GPTCloneBench  {

 public static int singleNumber(int[] nums)  {
	
    int answer = 0;
		
    LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
		
    for (int i = 0;
		 i < nums.length;
		 i ++)  {
		
        if (lhs.add (nums[i]))
            sn++;
			
        else
            lhs.remove (nums[i]);
			
    
		}
    Iterator itr = lhs.iterator ();
		 
    answer = (Integer)itr.next ();
		
    return answer;
		

	}


}