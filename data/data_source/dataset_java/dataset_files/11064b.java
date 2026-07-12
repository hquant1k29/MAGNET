public class GPTCloneBench  {

  static int countClamps (int [] arr)  {
	
    int count = 0;
		
    int prevNum = arr[0];
		
    for (int i = 1;
		 i < arr.length;
		 i++)  {
		
        if (arr[i] == prevNum)  {
			
            if (i != 0)  {
				
                count++;
					
            
				}
        
			}
        prevNum = arr[i];
			
    
		}
    return count;
		

	}


}