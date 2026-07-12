public class GPTCloneBench  {

 public static int [] MaxNumber (String [] arr)  {
	
    int [] Number_arr = new int [11];
		
    int j = 0;
		
    for (int i = 0;
		 i < arr.length;
		 i ++)  {
		
        int count = 0;
			
        String temp = arr[i];
			
        while (i < arr.length && temp.equals(arr[i]))  {
			
            count++;
				
            i++;
				
        
			}
        Number_arr[j] = count;
			
        j++;
			
        i--;
			
    
		}
    return Number_arr;
		

	}


}