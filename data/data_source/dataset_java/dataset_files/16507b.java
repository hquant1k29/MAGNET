public class GPTCloneBench  {

public int sum13(int[] nums)  {
	
    int sum = 0;
		
    for (int i : nums)  {
		
        sum = (i != 13) ? sum + i : sum;
			
    
		}
    return sum;
		

	}


}