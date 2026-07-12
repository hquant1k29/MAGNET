public class GPTCloneBench  {

public static void main (String [] args)  {
	
    int [][] matrix =  {
		 {
			1, 2, 2
			},  {
			2, 2, 3
			},  {
			0, 1, 2
			}
		};
    int outcome = 1;
		
    for (int x = 0;
		 x < matrix.length;
		 x ++)  {
		
        outcome *= matrix [x] [x];
			
    
		}
    System.out.println ("Outcome: " + outcome);
		

	}


}