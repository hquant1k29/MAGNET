public class GPTCloneBench  {

public static int singleNumber(int[] nums)  {
	
    int answer = 0;
		
    Stack stack = new Stack ();
		
    for (int i = 0;
		 i < nums.length;
		 i ++)  {
		
        stack.push (nums[i]);
			
    
		}
    while (!stack.isEmpty ())  {
		
        int test = (int) stack.pop ();
			
        if (Collections.frequency (Arrays.asList (nums), test) == 1)
            answer = test;
			
    
		}
    return answer;
		

	}


}