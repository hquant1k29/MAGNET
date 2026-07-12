public class GPTCloneBench  {

 public int solution (int [] A)  {
	
    if (A.length == 2) return Math.abs (A [0] - A [1]);
		
    int finalSum = Integer.MAX_VALUE;
		
    int leftSum = 0, rightSum = 0;
		
    for (int i = 0;
		 i < A.length - 1;
		 i++)  {
		
        leftSum = leftSum + A[i];
			
        rightSum = 0;
			
        for (int j = i + 1;
			 j < A.length;
			 j++)  {
			
            rightSum = rightSum + A[j];
				
            int sum = Math.abs(leftSum - rightSum);
				
            finalSum = Math.min(finalSum, sum);
				
        
			}
    
		}
    
    return finalSum;
		

	}


}