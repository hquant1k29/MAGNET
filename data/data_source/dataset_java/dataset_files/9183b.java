public class GPTCloneBench  {

 
public static void main (String [] args)  {
	
    int[] A =  {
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
		
        if (A[i] <= threshold)  {
			
            B[bCounter] = A[i];
				
            bCounter++;
				
        
			} else  {
			
            C[cCounter] = A[i];
				
            cCounter++;
				
        
			}
    
		}    System.out.println("Lowest To Highest" + Arrays.toString(B));
		
    System.out.println("Highest To Lowest" + Arrays.toString(C));
		

	}


}