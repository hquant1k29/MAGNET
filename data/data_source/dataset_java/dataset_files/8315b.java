public class GPTCloneBench  {

 public int [] zeroFront (int [] nums)  {
	
     if (nums == null)  {
		
        return null;
			
    
		}
    int [] result = new int [nums.length];
		
    int zerosIndex = 0;
		
    int othersIndex = result.length - 1;
		
    int counter = 0;
		
    while (counter < nums.length)  {
		
        if (nums[counter] == 0)  {
			
            result[zerosIndex] = 0;
				
            zerosIndex++;
				
            counter++;
				
        
			} else  {
			
            result[othersIndex] = nums[counter];
				
            othersIndex--;
				
            counter++;
				
        
			}
    
		}
    return result;
		

	}


}