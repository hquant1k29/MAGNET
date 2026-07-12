public class GPTCloneBench  {

 public static int singleNumber(int[] nums)  {
	
    int sumOfSet = 0, sumOfNums = 0;
		
    Set<Integer> set = new HashSet<>();
		
    for(int num : nums)  {
		
        if(!set.contains(num))  {
			
            sumOfSet += num;
				
            set.add(num);
				
        
			}
        sumOfNums += num;
			
    
		}
    return 2 * sumOfSet - sumOfNums;
		

	}


}