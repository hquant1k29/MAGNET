public class GPTCloneBench  {

 
public static void main(String[] args)
 {
	
	int[] A =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int t = 4;
		
    int size_b = 0;
		 // Size of B array 
    int size_c = 0;
		 // Size of C array     // Calculate the size of B and C array
    for (int i = 0;
		 i < A.length;
		 i++)
     {
		
        if (A[i] <= t)
         {
			
            size_b++;
				
        
			} else  {
			
            size_c++;
				
        
			}
    
		}    int[] B = new int[size_b];
		 // Create B array
    int[] C = new int[size_c];
		 // Create C array    // Put the element into the two array
    for (int i = 0, x = 0, y = 0;
		 i < A.length;
		 i++) 
     {
		
        if (A[i] <= t)
         {
			
            B[x] = A[i];
				
            System.out.println("B = " + B[x]);
				
            x++;
				
        
			} else  {
			
            C[y] = A[i];
				
            System.out.println("C = " + C[y]);
				
            y++;
				
        
			}
    
		}

	}


}