public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner in = new Scanner (System.in);
		
    int k = in.nextInt ();
		
    int leftStartDiagnol = 0;
		
    int rightStartDiagnol = k;
		
    int leftTotal = 0;
		
    int rightTotal = 0;
		
    int x [] [] = new int [k] [k];
		
    for (int a_i = 0;
		
    a_i < k;
		 a_i ++)  {
		
        for (int a_j = 0;
			
        a_j < k;
			 a_j ++)  {
			
            x [a_i] [a_j] = in.nextInt ();
				
        
			}
    
		}
    for (int a_i = 0;
		
    a_i < k;
		 a_i ++)  {
		
        boolean leftNotFound = true;
			
        boolean rightNotFound = true;
			
        rightStartDiagnol = -- rightStartDiagnol;
			
        for (int a_j = 0;
			
        a_j < k;
			 a_j ++)  {
			
            if (leftStartDiagnol == a_j && leftNotFound)  {
				
                leftTotal = leftTotal + x [a_i] [a_j];
					
                leftNotFound = false;
					
            
				}
            if (rightStartDiagnol == a_j && rightNotFound)  {
				
                rightTotal = rightTotal + x [a_i] [a_j];
					
                rightNotFound = false;
					
            
				}
        
			}
        leftStartDiagnol = ++ leftStartDiagnol;
			
    
		}
    int result = leftTotal - rightTotal;
		
    System.out.println (Math.abs (result));
		

	}


}