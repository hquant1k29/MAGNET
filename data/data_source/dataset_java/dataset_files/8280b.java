public class GPTCloneBench  {

public static void bubbleSort(int[] arr)  {
	
    int n = arr.length;
		  
    int temp = 0;
		  
    int i = 0;
		
    while(i < n)  {
		
        int j = 1;
			
        while(j < (n - i))  {
			
            if (arr[j - 1] > arr[j])  {
				
                temp = arr[j - 1];
					
                arr[j - 1] = arr[j];
					
                arr[j] = temp;
					
            
				}
            j++;
				
        
			}
        i++;
			
    
		}

	}


}