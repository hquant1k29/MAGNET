public class GPTCloneBench  {

 public static int [] MaxNumber (String [] arr)  {
	
    int [] Number_arr = new int [11];
		
    int j = 0;
		
    for (int i = 0;
		 i < arr.length - 1;
		 i ++)  {
		
        int count = 1;
			
        for (int k = i+1;
			 k < arr.length;
			 k++)  {
			
            if (arr[i].equals(arr[k]))  {
				
                count++;
					
            
				} else  {
				
                i = k - 1;
					
                break;
					
            
				}
        
			}
        Number_arr[j] = count;
			
        j++;
			
    
		}
    return Number_arr;
		

	}


}