public class GPTCloneBench  {

 public static int singleNumber (int [] nums)  {
	
    int answer = 0;
		
    Map<Integer, Boolean> m = new HashMap<>();
		 
    for (int i = 0;
		 i < nums.length;
		 i ++)  {
		
        m.put (nums [i], true);
			
    
		}
    for (int i = 0;
		 i < nums.length;
		 i ++)  {
		
        int test = nums [i];
			
        if (!m.containsKey(test))  {
			
            answer = nums [i];
				
        
			}
    
		}
    return answer;
		

	}


}