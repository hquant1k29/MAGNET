public class GPTCloneBench  {

 public static int [] MaxNumber (String [] arr)  {
	
    int [] Number_arr = new int [11];
		
    int count = 0;
		
    int j = 0;
		
    for (int i = 0;
		 i < arr.length;
		 i ++)  {
		
        int k = 0;
			
        while (k < arr.length && arr[i].equals(arr[k]))  {
			
            count++;
				
            k++;
				
        
			}
        Number_arr[j] = count;
			
        j++;
			
        count = 0;
			
        i += k - 1;
			
    
		}
    return Number_arr;
		

	}


}