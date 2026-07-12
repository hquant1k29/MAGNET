public class GPTCloneBench  {

public static int singleNumber (int [] nums)  {
	
    Set<Integer> uniqueNums = new HashSet<>();
		
    int sumOfSet = 0, sumOfArray = 0;
		
    for (int num : nums)  {
		
        if (!uniqueNums.add(num))  {
			
            sumOfSet += num;
				
        
			}
        sumOfArray += num;
			
    
		}
    return 2 * sumOfSet - sumOfArray;
		

	}


}