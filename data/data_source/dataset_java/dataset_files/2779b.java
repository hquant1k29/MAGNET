public class GPTCloneBench  {

public static void main (String [] args)  {
	
    Scanner in = new Scanner (System.in);
		
    int m = in.nextInt ();
		
    int leftStartDiagnol = 0;
		
    int rightStartDiagnol = m;
		
    int leftTotal = 0;
		
    int rightTotal = 0;
		
    int b [] [] = new int [m] [m];
		
    for (int a_i = 0;
		
    a_i < m;
		 a_i ++)  {
		
        for (int a_j = 0;
			
        a_j < m;
			 a_j ++)  {
			
            b [a_i] [a_j] = in.nextInt ();
				
        
			}
    
		}
    for (int a_i = 0;
		
    a_i < m;
		 a_i ++)  {
		
        boolean leftNotFound = true;
			
        boolean rightNotFound = true;
			
        rightStartDiagnol = -- rightStartDiagnol;
			
        for (int a_j = 0;
			
        a_j < m;
			 a_j ++)  {
			
            if (leftStartDiagnol == a_j && leftNotFound)  {
				
                leftTotal = leftTotal + b [a_i] [a_j];
					
                leftNotFound = false;
					
            
				}
            if (rightStartDiagnol == a_j && rightNotFound)  {
				
                rightTotal = rightTotal + b [a_i] [a_j];
					
                rightNotFound = false;
					
            
				}
        
			}
        leftStartDiagnol = ++ leftStartDiagnol;
			
    
		}
    int score = leftTotal - rightTotal;
		
    System.out.println (Math.abs (score));
		

	}


}