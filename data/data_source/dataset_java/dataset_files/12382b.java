public class GPTCloneBench  {

  static int countClamps(int[] array)  {
	
    int clamps = 0;
		
    int elementBefore = array[0];
		
    for (int element : array)  {
		
    
        if (element == elementBefore)  {
			
            clamps++;
				
        
			}
        elementBefore = element;
			
    
		}
    return clamps;
		

	}


}