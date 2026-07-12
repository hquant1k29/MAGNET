public class GPTCloneBench  {

public static int singleNumber(int[] nums)  {
	
    HashSet<Integer> set = new HashSet<Integer>();
		
    for(int num : nums) {
		
        if(!set.add(num)) {
			
            set.remove(num);
				
        
			}
    
		}
    return (int)set.toArray()[0];
		

	}


}