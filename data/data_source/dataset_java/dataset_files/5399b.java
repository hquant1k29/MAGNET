public class GPTCloneBench  {

 public int [] zeroFront (int [] numbers)  {
	
    if (numbers == null)  {
		
        return null;
			
    
		}
    int zerosPos = 0;
		
    for (int i = 0;
		
    i < numbers.length;
		 ++ i)  {
		
        if (numbers [i] == 0)  {
			
            int swap = numbers [zerosPos];
				
            numbers [zerosPos] = numbers [i];
				
            numbers [i] = swap;
				
            ++ zerosPos;
				
        
			}
    
		}
    return numbers;
		

	}


}