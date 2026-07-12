public class GPTCloneBench  {

 public int solution (int [] A)  {
	
    if (A.length == 2) return Math.abs (A [0] - A [1]);
		
    int [] left = new int [A.length - 1];
		
    left [0] = A [0];
		
    int [] right = new int [A.length-1];
		
    right [A.length-2] = A [A.length-1];
		
    int finalSum = Integer.MAX_VALUE;
		
    
    for (int i = 0;
		 i < A.length-1;
		 i++)  {
		 
        int sum = 0;
			
        for (int j = 0;
			 j <= i;
			 j++)  {
			
            left[j] = left[j] + A[j];
				
        
			}        for (int k = A.length - 1;
			 k > i;
			 k--)  {
			
            right[k-1] = right[k] + A[k];
				
        
			}
        sum = Math.abs(left[i] - right[i]);
			
        finalSum = Math.min(finalSum, sum);
			
    
		}
    
    return finalSum;
		

	}


}