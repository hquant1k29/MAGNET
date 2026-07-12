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
			
        right[A.length-i-2] = right[A.length-i-1]+A[A.length-i-1];
			
        int sum = Math.abs(left[i]-right[A.length-i-2]);
			
        finalSum = Math.min(finalSum, sum);
			
    
		}
    
    return finalSum;
		

	}


}