public class GPTCloneBench  {

  public int [] zeroFront(int [] nums)  {
	
    if (nums == null)  {
		
        return null;
			
    
		}
    int [] result = new int [nums.length];
		
    int countOfZeros = 0;
		    for (int i = 0;
		 i < nums.length;
		 ++ i)  {
		
        if (nums [i] == 0)  {
			
            result [countOfZeros] = 0;
				
            countOfZeros++;
				
        
			}
    
		}
    for (int i = 0;
		 i < nums.length;
		 ++ i)  {
		
        if (nums [i] != 0)  {
			
            result [countOfZeros] = nums [i];
				
            countOfZeros++;
				
        
			}
    
		}
    return result;
		

	}


}