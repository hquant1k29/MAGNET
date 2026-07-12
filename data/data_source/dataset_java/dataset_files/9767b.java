public class GPTCloneBench  {

public static int singleNumber (int [] nums)  {
	
    int answer = 0;
		
    HashSet hs = new HashSet();
		
    for (int i = 0;
		
    i < nums.length;
		 i ++)  {
		
        int test = nums [i];
			
        if (hs.contains(test))  {
			
            hs.remove(test);
				
        
			} else  {
			
            hs.add(test);
				
        
			}
    
		}
    for (int x : hs)  {
		
        answer = x;
			
    
		}
    return answer;
		

	}


}