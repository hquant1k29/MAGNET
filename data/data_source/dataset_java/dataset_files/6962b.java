public class GPTCloneBench  {

 public static void main (String [] args)  {
	 
    Scanner in = new Scanner (System.in);
		
    int n = in.nextInt();
		
    int leftDiagStart = 0;
		
    int rightDiagStart = n - 1;
		
    int leftTotal = 0;
		
    int rightTotal = 0;
		
    int mat [][] = new int [n][n];
		
    for (int row = 0;
		 row < n;
		 row++)  {
		
        for (int col = 0;
			 col < n;
			 col++)  {
			
            mat [row][col] = in.nextInt();
				
        
			}
    
		}
    for (int row = 0;
		 row < n;
		 row++)  {
		
        boolean leftFound = false;
			
        boolean rightFound = false;
			
        leftDiagStart++;
			
        for (int col = 0;
			 col < n;
			 col++)  {
			
            if (leftDiagStart == col && !leftFound)  {
				
                leftTotal = leftTotal + mat [row][col];
					
                leftFound = true;
					
            
				}
            if (rightDiagStart == col && !rightFound)  {
				
                rightTotal = rightTotal + mat [row][col];
					
                rightFound = true;
					
            
				}
        
			}
        rightDiagStart--;
			
    
		}
    int diff = leftTotal - rightTotal;
		
    System.out.println (Math.abs (diff));
		

	}


}