public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [] A =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int threshold = 4;
		
    int[] B = new int[A.length];
		
    int[] C = new int[A.length];
		
    int bCounter = 0;
		
    int cCounter = 0;
		    for (int i = 0;
		i < A.length;
		i++) {
		
        if (A[i] > threshold)  {
			
            C[cCounter] = A[i];
				
            cCounter++;
				
        
			} else  {
			
            B[bCounter] = A[i];
				
            bCounter++;
				
        
			}
    
		}    System.out.println("Values Lower than Threshold : " + Arrays.toString(B));
		
    System.out.println("Values Greater than Threshold : " + Arrays.toString(C));
		

	}


}