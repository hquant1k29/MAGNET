public class GPTCloneBench  {

 public int solution (int [] A)  {
	
    if (A.length == 2) return Math.abs (A [0] - A [1]);
		
    int [] left = new int [A.length - 1];
		
    left [0] = A [0];
		
    int [] right = new int [A.length - 1];
		
    right [A.length - 2] = A [A.length - 1];
		
    int finalSum = Integer.MAX_VALUE;
		
    
    for (int i = 1;
		 i < A.length - 1;
		 i++)  {
		
        left[i] = left[i-1]+A[i];
			
        for (int j = A.length - 2;
			 j >= i;
			 j--)  {
			
            right[j] = right[j+1] + A[j+1];
				
            int sum = Math.abs(left[i]-right[j]);
				
            finalSum = Math.min(finalSum, sum);
				
        
			}
    
		}
    
    return finalSum;
		

	}


}