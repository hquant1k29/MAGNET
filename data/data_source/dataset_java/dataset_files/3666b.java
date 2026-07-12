public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [] A =  {
		9, 5, 4, 3, 2, 1, 34, 53
		};
    int t = 4;
		
    int count = 0;
		
    for (int i = 0;
		
    i < A.length;
		 i ++)  {
		
        if (A [i] >= t)  {
			
            count ++;
				
        
			}
    
		}
    int [] B = new int [A.length - count];
		
    int [] C = new int [count];
		
    for (int i = 0, j = 0, k = 0;
		
    i < A.length;
		 i ++)  {
		
        if (A [i] >= t)  {
			
            C [j] = A [i];
				
            System.out.println ("C = " + C [j]);
				
            j ++;
				
        
			} else  {
			
            B [k] = A [i];
				
            System.out.println ("B = " + B [k]);
				
            k ++;
				
        
			}
    
		}

	}


}