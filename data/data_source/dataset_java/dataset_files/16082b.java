public class GPTCloneBench  {

public int solution (int X, int[] A)  {
	
    int[] arr = new int[X];
		
    int index = -1;
		
    boolean flag = false;
		
    for (int i=0;
		 i<A.length;
		 i++)  {
		
        if (A[i] <= X && arr[A[i]-1] == 0)  {
			
            arr[A[i]-1] = A[i];
				
            flag = true;
				
            for (int value : arr)  {
				
                if (value == 0)  {
					
                    flag = false;
						
                
					}
            
				}
            if (flag)  {
				
                index = i;
					
                break;
					
            
				}
        
			}
    
		}
    return index;
		

	}


}