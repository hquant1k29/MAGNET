public class GPTCloneBench  {

public static int singleNumber (int [] nums)  {
	
    int answer = 0;
		
    HashMap<Integer, Integer> hm = new HashMap<> ();
		
    for (int i = 0;
		
    i < nums.length;
		 i ++)  {
		
        hm.put (nums [i], i);
			
    
		}
    for (int i = 0;
		
    i < nums.length;
		 i ++)  {
		
        int test = nums [i];
			
        if (!hm.containsKey (test))  {
			
            answer = nums [i];
				
        
			}
    
		}
    return answer;
		

	}


}