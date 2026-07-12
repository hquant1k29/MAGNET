public class GPTCloneBench  {

public static void main(String[] args)
 {
	
	int[] A =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    	int divider = 4;
		
    	int count_low = 0;
		 // Count for Low array 
    	int count_high = 0;
		 // Count for High array     	// Calculate size of Low and High
    	for (int idx = 0;
		 idx < A.length;
		 idx++)
    	 {
		
        	if (A[idx] <= divider)
        	 {
			
            		count_low++;
				
        	
			} else  {
			
            		count_high++;
				
        	
			}
    	
		}    	int[] low = new int[count_low];
		 // Create Low array
    	int[] high = new int[count_high];
		 // Create High array    	// Put the element into two array
    	for (int idx = 0, l_idx = 0, h_idx = 0;
		 idx < A.length;
		 idx++)
    	 {
		
        	if (A[idx] <= divider)
        	 {
			
            		low[l_idx] = A[idx];
				
            		System.out.println("Low = " + low[l_idx]);
				
            		l_idx++;
				
        	
			} else  {
			
            		high[h_idx] = A[idx];
				
            		System.out.println("High = " + high[h_idx]);
				
            		h_idx++;
				
        	
			}
    	
		}

	}


}