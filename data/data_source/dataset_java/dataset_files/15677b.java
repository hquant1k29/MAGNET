public class GPTCloneBench  {

public static int singleNumber (int [] nums)  {
	
    int result = 0;
		
    for(int value : nums)  {
		
        result ^= value;
			
    
		}
    return result;
		

	}


}