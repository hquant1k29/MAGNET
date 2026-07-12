public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [] A =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int t = 4;
		
    int[] B = new int[A.length];
		
    int[] C = new int[A.length];
		
    int bCounter = 0;
		
    int cCounter = 0;
		    for (int i = 0;
		 i < A.length;
		 i++) {
		
        if (A[i] < t)  {
			
            B[bCounter] = A[i];
				
            bCounter++;
				
        
			} else  {
			
            C[cCounter] = A[i];
				
            cCounter++;
				
        
			}
    
		}    System.out.println("Elements below t are: " + Arrays.toString(B));
		
    System.out.println("Elements above t are: " + Arrays.toString(C));
		

	}


}