public class GPTCloneBench  {

  static int countClamps(int[] arr)  {
	
    int count = 0;
		
    boolean repeated = false;
		
    
    for (int i = 0;
		 i < arr.length;
		 i++) {
		
        if(i == 0) continue;
			
        if (arr[i] == arr[i-1] && !repeated) {
			
            repeated = true;
				
            count++;
				
        
			}
        else
            repeated = false;
			
    
		}
    return count;
		

	}


}