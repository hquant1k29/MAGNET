public class GPTCloneBench  {

public static int singleNumber (int [] nums)  {
	
    Set<Integer> set = new HashSet<>();
		
    int sumOfNums = 0, sumOfSet = 0;
		
    for (int num : nums)  {
		
        if (!set.add(num)) {
			
            sumOfNums += num;
				
        
			} else  {
			
            sumOfSet += num;
				
        
			}
    
		}
    return 2 * sumOfSet - sumOfNums;
		

	}


}