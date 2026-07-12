public class GPTCloneBench  {

public static int singleNumber (int [] nums)  {
	
    int answer = 0;
		
    HashMap<Integer, Integer> hm = new HashMap<Integer, Integer>();
		
    for (int i = 0;
		
    i < nums.length;
		 i ++)  {
		
        hm.put(nums[i], hm.getOrDefault(nums[i], 0) + 1);
			
    
		}
    for (int i = 0;
		
    i < nums.length;
		 i ++)  {
		
        if (hm.get(nums[i]) == 1)  {
			
            answer = nums [i];
				
        
			}
    
		}
    return answer;
		

	}


}