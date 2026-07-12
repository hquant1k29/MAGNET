public class GPTCloneBench  {

 public static int [] MaxNumber (String [] arr)  {
	
    int [] Number_arr = new int [11];
		
    int j = 0;
		
    for (int i = 0;
		 i < arr.length;
		 i ++)  {
		
        int count = 1;
			
        for (int k = i + 1;
			 k < arr.length;
			 k ++)  {
			
            if (arr[i].equals(arr[k]))  {
				
                count++;
					
            
				}
        
			}
        Number_arr[j] = count;
			
        j++;
			
        i += count - 1;
			
    
		}
    return Number_arr;
		

	}


}