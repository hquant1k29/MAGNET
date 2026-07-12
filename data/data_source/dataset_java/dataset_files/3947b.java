public class GPTCloneBench  {

 public static int singleNumber (int [] nums)  {
	
    int answer = 0;
		
    Set<Integer> set = new HashSet<>();
		
    for (int i = 0;
		 i < nums.length;
		 i ++)  {
		
        set.add (nums [i]);
			
    
		}
    for (int i = 0;
		 i < nums.length;
		 i ++)  {
		
        int test = nums [i];
			
        if (!set.contains(test))  {
			
            answer = nums [i];
				
        
			}
    
		}
    return answer;
		

	}


}