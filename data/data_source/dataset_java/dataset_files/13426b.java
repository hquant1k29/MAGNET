public class GPTCloneBench  {

public static void bubbleSort(int a[])  {
	
    int n = a.length;
		
    for(int k = 0;
		 k< n-1;
		 k++)  {
		
        boolean swap = false;
			
        for(int i = 0;
			 i < n-k-1;
			 i++)  {
			
            if(a[i] > a[i+1])  {
				
                int temp = a[i];
					
                a[i] = a[i+1];
					
                a[i+1] = temp;
					
                swap = true;
					
            
				}
        
			}
        if (!swap)
            break;
			
    
		}

	}


}