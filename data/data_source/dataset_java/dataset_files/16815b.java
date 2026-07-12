public class GPTCloneBench  {

 public int solution (int [] A)  {
	
    if (A.length == 2) return Math.abs (A [0] - A [1]);
		
    int [] left = new int [A.length];
		
    left [0] = A [0];
		
    int finalSum = Integer.MAX_VALUE;
		
    
    for (int i = 1;
		 i < A.length;
		 i++)  {
		
        left[i] = left[i-1]+A[i];
			
        int right = 0;
			
        for (int j = A.length - 1;
			 j > i;
			 j--)  {
			
            right += A[j];
				
        
			}
        int sum = Math.abs(left[i]-right);
			
        finalSum = Math.min(finalSum, sum);
			
    
		}
    
    return finalSum;
		

	}


}