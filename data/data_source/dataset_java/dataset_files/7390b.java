public class GPTCloneBench  {

 public static int [] MaxNumber (String [] arr)  {
	
    int [] Number_arr = new int [11];
		
    int j = 0;
		
    for (int i = 0;
		 i < arr.length - 1;
		 i ++)  {
		
        int count = 0;
			
        if (arr[i].equals(arr[i+1]))  {
			
            count++;
				
            while (i < arr.length && arr[i].equals(arr[i+1]))  {
				
                count++;
					
                i++;
					
            
				}
           Number_arr[j] = count;
				
            j++;
				
        
			}
    
		}
    return Number_arr;
		

	}


}