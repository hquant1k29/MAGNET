public class GPTCloneBench  {

 public int solution (int [] A)  {
	
    if (A.length == 2) return Math.abs (A [0] - A [1]);
		
    int [] S = new int [A.length - 1];
		
    S[0] = A[0];
		
    int LeftSum = A[0];
		
    int RightSum = 0;
		
    int finalSum = Integer.MAX_VALUE;
		
    
    for (int i = 1;
		 i < A.length;
		 i++)  {
		
        RightSum += A[i];
			
        S[i] = LeftSum - RightSum;
			 
        finalSum = Math.min(finalSum, Math.abs(S[i]));
			
        LeftSum += A[i];
			
    
		}
    return finalSum;
		

	}


}