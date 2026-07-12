public class GPTCloneBench  {

 public int solution (int [] A)  {
	
    if (A.length == 2) return Math.abs (A [0] - A [1]);
		
    int [] left = new int [A.length - 1];
		
    left [0] = A [0];
		
    int [] right = new int [A.length - 1];
		
    right [A.length - 2] = A [A.length - 1];
		
    int finalSum = Integer.MAX_VALUE;
		
    int leftSum = 0, rightSum = 0;
		    for (int i = 1;
		 i < A.length - 1 ;
		 i++)  {
		
        rightSum = rightSum + A[i+1];
			
        left[i] = leftSum + A[i];
			
        right[A.length-i-2] = rightSum;
			
        int sum = Math.abs(left[i] - right[A.length-i-2]);
			
        finalSum = Math.min(finalSum, sum);
			
        leftSum = leftSum + A[i];
			
    
		}
    
    return finalSum;
		

	}


}